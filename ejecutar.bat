@echo off
REM Compilar todas las clases con el conector MySQL
javac -cp ".;lib/mysql-connector-j-9.4.0.jar;src" src/Main.java src/modelo/*.java src/vista/*.java src/controlador/*.java
IF %ERRORLEVEL% NEQ 0 (
    echo Error al compilar. Revisa los mensajes anteriores.
    pause
    exit /b 1
)

REM Ejecutar la aplicación
java -cp ".;lib/mysql-connector-j-9.4.0.jar;src" Main
pause
