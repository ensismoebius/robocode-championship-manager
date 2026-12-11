@echo off
rem Builds the program when needed and runs it. What is missing (Java 21, Maven, Robocode) is installed first,
rem for the current user only, without administrator rights.
rem
rem Usage: run.bat [--build] [--test]
rem   --build  rebuilds even if nothing changed
rem   --test   also runs the automated tests when building

setlocal
cd /d "%~dp0"

set "FORCE="
set "TEST="

:arguments
if "%~1"=="" goto check_java
if /i "%~1"=="--build" goto option_build
if /i "%~1"=="--test" goto option_test
if /i "%~1"=="-h" goto help
if /i "%~1"=="--help" goto help
echo Unknown option: %~1 (see --help) >&2
exit /b 1
:option_build
set "FORCE=1"
shift
goto arguments
:option_test
set "TEST=1"
shift
goto arguments

:help
echo Usage: run.bat [--build] [--test]
echo   --build  rebuilds even if nothing changed
echo   --test   also runs the automated tests when building
exit /b 0

:check_java
rem The tools this script installed before, if any, come first
set "TOOLS=%LOCALAPPDATA%\rcm-tools"
if exist "%TOOLS%\jdk\bin\java.exe" set "PATH=%TOOLS%\jdk\bin;%PATH%"
if exist "%TOOLS%\maven\bin\mvn.cmd" set "PATH=%TOOLS%\maven\bin;%PATH%"
call :read_java
if %JAVA_MAJOR% GEQ 21 goto check_maven
echo Java 21 or newer not found, installing it...
call :install jdk
if errorlevel 1 exit /b 1
set "PATH=%TOOLS%\jdk\bin;%PATH%"
call :read_java
if %JAVA_MAJOR% LSS 21 goto no_java

:check_maven
where mvn >nul 2>&1
if not errorlevel 1 goto check_robocode
echo Maven not found, installing it...
call :install maven
if errorlevel 1 exit /b 1
set "PATH=%TOOLS%\maven\bin;%PATH%"

:check_robocode
rem The folder the program is configured with, or one of the usual ones
powershell -NoProfile -Command "$folders = @(\"$env:USERPROFILE\robocode\", 'C:\robocode'); $config = \"$env:USERPROFILE\robocodeChampManager.config\"; if (Test-Path $config) { $line = Select-String -Path $config -Pattern '^robocodePath=(.*)$'; if ($line) { $folders += ($line.Matches[0].Groups[1].Value -replace '\\(.)', '$1') } }; if ($folders | Where-Object { Test-Path (Join-Path $_ 'libs\robocode.jar') }) { exit 0 }; exit 1"
if not errorlevel 1 goto find_jar
echo Robocode not found, installing it...
call :install robocode
if errorlevel 1 exit /b 1
echo Robocode installed in %USERPROFILE%\robocode: give this folder to the program when it asks.

:find_jar
set "VERSION="
for /f "usebackq delims=" %%v in (`powershell -NoProfile -Command "([xml](Get-Content -Raw -Encoding UTF8 pom.xml)).project.version"`) do set "VERSION=%%v"
if not defined VERSION goto no_version
set "JAR_NAME=RobocodeChampManager-%VERSION%-all.jar"
set "JAR=target\%JAR_NAME%"

rem Rebuilds if the jar is missing or older than any source
if defined FORCE goto build
if not exist "%JAR%" goto build
powershell -NoProfile -Command "$built = (Get-Item $env:JAR).LastWriteTime; $paths = @('pom.xml', 'src'); if ($env:TEST) { $paths += 'test' }; if (Get-ChildItem $paths -Recurse | Where-Object { $_.LastWriteTime -gt $built } | Select-Object -First 1) { exit 1 }"
if errorlevel 1 goto build
goto check_running

:build
set "SKIP_TESTS=-DskipTests"
if defined TEST set "SKIP_TESTS="
echo Building with Maven (the first build downloads the libraries, it takes a few minutes)...
call mvn -B package %SKIP_TESTS%
if errorlevel 1 exit /b 1

:check_running
rem A leftover instance holds the port of the registration web server
powershell -NoProfile -Command "$running = Get-CimInstance Win32_Process -Filter \"Name = 'java.exe' OR Name = 'javaw.exe'\" | Where-Object { $_.CommandLine -like ('*-jar*' + $env:JAR_NAME + '*') }; if ($running) { Write-Host ('The program is already running (pid ' + ($running.ProcessId -join ' ') + ').'); Write-Host 'Close it, or end it in the Task Manager.'; exit 1 }"
if errorlevel 1 exit /b 1

java -jar "%JAR%"
exit /b %errorlevel%

:no_java
echo Java 21 or newer could not be installed >&2
exit /b 1
:no_version
echo Could not read the version from pom.xml >&2
exit /b 1

rem Sets JAVA_MAJOR (0 when there is no JDK) and JAVA_HOME, which Maven and the battles use
:read_java
set "JAVA_MAJOR=0"
set "JAVA_VERSION="
where javac >nul 2>&1
if errorlevel 1 exit /b 0
for /f "tokens=3" %%v in ('java -version 2^>^&1 ^| findstr /i /c:" version "') do if not defined JAVA_VERSION set "JAVA_VERSION=%%~v"
if not defined JAVA_VERSION exit /b 0
for /f "delims=.-+" %%m in ("%JAVA_VERSION%") do set "JAVA_MAJOR=%%m"
for /f "tokens=1,* delims==" %%a in ('java -XshowSettings:properties -version 2^>^&1 ^| findstr /c:"java.home ="') do for /f "tokens=*" %%h in ("%%b") do set "JAVA_HOME=%%h"
exit /b 0

rem Installs one tool: jdk, maven or robocode
:install
powershell -NoProfile -ExecutionPolicy Bypass -File packaging\setup-windows-tools.ps1 -Tools "%TOOLS%" -Only %1
exit /b %errorlevel%
