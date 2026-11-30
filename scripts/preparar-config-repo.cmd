@echo off
setlocal

set "DEST=%USERPROFILE%\ms-av-03-config-repo"
set "SOURCE=%~dp0..\config-repo-template"

echo Preparando repositorio de configuracoes em:
echo %DEST%
echo.

if exist "%DEST%" (
    echo Removendo repositorio anterior...
    rmdir /S /Q "%DEST%"
)

mkdir "%DEST%"
xcopy /E /I /Y "%SOURCE%\*" "%DEST%\" >nul

cd /d "%DEST%"

git init -b main
if errorlevel 1 exit /b 1

git add .
git commit -m "Configuracoes iniciais MS-AV-03"
if errorlevel 1 exit /b 1

echo.
echo Repositorio de configuracoes preparado com sucesso.
echo Caminho: %DEST%
endlocal
