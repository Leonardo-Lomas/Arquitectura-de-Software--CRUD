const seleccionarTodos = document.querySelector('#seleccionar-todos');
const casillas = [...document.querySelectorAll('.producto-checkbox')];
const cuentaSeleccion = document.querySelector('#cuenta-seleccion');
const modalProducto = document.querySelector('#modal-producto');
const formularioProducto = document.querySelector('#form-producto');
const tituloProducto = document.querySelector('#titulo-producto');
const modalEliminar = document.querySelector('#modal-eliminar');
const detalleEliminar = document.querySelector('#detalle-eliminar');
const confirmarEliminar = document.querySelector('#confirmar-eliminar');
const formularioIndividual = document.querySelector('#form-individual');
const formularioLote = document.querySelector('#form-lote');
const campos = ['codigoBarras', 'nombre', 'categoria', 'precio', 'stock'];

function actualizarSeleccion() {
    const cantidad = casillas.filter(casilla => casilla.checked).length;
    seleccionarTodos.checked = cantidad > 0 && cantidad === casillas.length;
    seleccionarTodos.indeterminate = cantidad > 0 && cantidad < casillas.length;
    cuentaSeleccion.textContent = cantidad === 1 ? '1 seleccionado' : cantidad + ' seleccionados';
    return cantidad;
}

seleccionarTodos.addEventListener('change', () => {
    casillas.forEach(casilla => { casilla.checked = seleccionarTodos.checked; });
    actualizarSeleccion();
});
casillas.forEach(casilla => casilla.addEventListener('change', actualizarSeleccion));
window.addEventListener('pageshow', actualizarSeleccion);
actualizarSeleccion();

function abrirProducto(titulo, url, valores) {
    tituloProducto.textContent = titulo;
    formularioProducto.action = url;
    campos.forEach(campo => {
        const entrada = formularioProducto.elements.namedItem(campo);
        entrada.value = valores[campo] ?? '';
        entrada.classList.remove('campo-invalido');
    });
    formularioProducto.querySelectorAll('.error-campo').forEach(error => { error.hidden = true; });
    modalProducto.showModal();
}

document.querySelector('#abrir-crear').addEventListener('click', () => {
    abrirProducto('Agregar producto', formularioProducto.dataset.crear, {});
});
document.querySelectorAll('.editar').forEach(boton => {
    boton.addEventListener('click', () => abrirProducto('Editar producto', boton.dataset.url, boton.dataset));
});

document.querySelectorAll('.eliminar').forEach(boton => {
    boton.addEventListener('click', () => {
        formularioIndividual.action = boton.dataset.url;
        confirmarEliminar.setAttribute('form', formularioIndividual.id);
        detalleEliminar.textContent = 'Se eliminará ' + boton.dataset.nombre + ' del inventario.';
        modalEliminar.showModal();
    });
});
document.querySelector('#eliminar-seleccion').addEventListener('click', () => {
    const cantidad = actualizarSeleccion();
    if (cantidad === 0) {
        formularioLote.requestSubmit();
        return;
    }
    confirmarEliminar.setAttribute('form', formularioLote.id);
    detalleEliminar.textContent = cantidad === 1 ? 'Se eliminará el producto seleccionado.'
        : 'Se eliminarán los ' + cantidad + ' productos seleccionados.';
    modalEliminar.showModal();
});

document.querySelectorAll('[data-cerrar]').forEach(boton => {
    boton.addEventListener('click', () => boton.closest('dialog').close());
});

if (modalProducto.dataset.abrir === 'true') {
    modalProducto.showModal();
    formularioProducto.querySelector('.campo-invalido')?.focus();
}
