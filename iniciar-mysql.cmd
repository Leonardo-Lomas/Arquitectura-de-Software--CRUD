@echo off
setlocal
title MySQL 8.4

set "MYSQL_BIN=%ProgramFiles%\MySQL\MySQL Server 8.4\bin"
set "MYSQL_CONFIG=%ProgramData%\MySQL\MySQL Server 8.4\my.ini"

if not exist "%MYSQL_BIN%\mysqld.exe" (
    echo No se encontro mysqld.exe en "%MYSQL_BIN%".
    pause
    exit /b 1
)

if not exist "%MYSQL_CONFIG%" (
    echo No se encontro la configuracion de MySQL en "%MYSQL_CONFIG%".
    pause
    exit /b 1
)

"%MYSQL_BIN%\mysqladmin.exe" --no-defaults --host=127.0.0.1 --port=3306 --user=root --connect-timeout=2 ping >nul 2>&1
if not errorlevel 1 (
    echo MySQL ya esta en ejecucion en el puerto 3306.
    pause
    exit /b 0
)

set "MYSQL_LAUNCHER=%~f0"
"%SystemRoot%\System32\WindowsPowerShell\v1.0\powershell.exe" -NoProfile -NonInteractive -Command ^
    "$usuario = [Security.Principal.WindowsPrincipal]::new([Security.Principal.WindowsIdentity]::GetCurrent()); if ($usuario.IsInRole([Security.Principal.WindowsBuiltInRole]::Administrator)) { exit 0 }; Write-Host 'Acepta el aviso de Windows para iniciar MySQL.'; try { Start-Process -FilePath $env:MYSQL_LAUNCHER -Verb RunAs -WindowStyle Normal -ErrorAction Stop; exit 2 } catch { [Console]::Error.WriteLine($_.Exception.Message); exit 1 }"
if "%ERRORLEVEL%"=="2" exit /b 0
if errorlevel 1 (
    echo MySQL necesita permisos de administrador para acceder a sus datos.
    pause
    exit /b 1
)

echo Espera el mensaje "ready for connections" y deja abierta esta ventana.
"%MYSQL_BIN%\mysqld.exe" "--defaults-file=%MYSQL_CONFIG%" --console
set "MYSQL_EXIT=%ERRORLEVEL%"

if not "%MYSQL_EXIT%"=="0" (
    echo MySQL termino con el codigo %MYSQL_EXIT%. Revisa los mensajes anteriores.
    pause
)

exit /b %MYSQL_EXIT%
