@echo off
REM Build script for Learning Progress Tracker (Windows)

echo Compiling Learning Progress Tracker...
if not exist out mkdir out

REM Compile every Java source in the flat src\ folder
javac -d out src\*.java

if %ERRORLEVEL% EQU 0 (
    echo Build successful!
    echo Run with: run.bat
) else (
    echo Build failed!
    exit /b 1
)
