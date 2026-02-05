@echo off
setlocal

echo Que veux-tu faire ?
echo [1] Compiler uniquement
echo [2] Exécuter uniquement
echo [3] Compiler ET exécuter
set /p choix="Ton choix (1/2/3) : "

:: Configuration des chemins
set JAVAFX_LIB="C:\Program Files\javafx-sdk-21\javafx-sdk-21.0.7\lib"
set CP_SRC=lib/postgresql-42.7.6.jar
set CP_OUT=out;lib/postgresql-42.7.6.jar

if "%choix%"=="1" goto :compile
if "%choix%"=="2" goto :run
if "%choix%"=="3" goto :compile_and_run

echo Choix invalide.
pause
exit /b

:compile
echo Compilation...
javac --module-path %JAVAFX_LIB% --add-modules javafx.controls -cp %CP_SRC% -d out src\MainApp.java src\controller\TaskManager.java src\dao\TaskDAO.java src\model\Task.java
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Erreur lors de la compilation.
    pause
    exit /b
)
echo ✅ Compilation réussie.
pause
exit /b

:run
echo Exécution...
java --module-path %JAVAFX_LIB% --add-modules javafx.controls -cp %CP_OUT% MainApp
pause
exit /b

:compile_and_run
echo Compilation...
javac --module-path %JAVAFX_LIB% --add-modules javafx.controls -cp %CP_SRC% -d out src\MainApp.java src\controller\TaskManager.java src\dao\TaskDAO.java src\model\Task.java
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Erreur lors de la compilation.
    pause
    exit /b
)
echo ✅ Compilation réussie.
echo Exécution...
java --module-path %JAVAFX_LIB% --add-modules javafx.controls -cp %CP_OUT% MainApp
pause
exit /b
