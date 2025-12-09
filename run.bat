@echo off
REM Run script for Learning Progress Tracker (Windows)

if not exist out (
    echo Please build first: build.bat
    exit /b 1
)

java -cp out MainGUI
