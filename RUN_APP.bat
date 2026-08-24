@echo off
echo Building and installing the app...
cd /d "%~dp0"
call gradlew.bat assembleDebug
echo.
echo Installing on device...
adb install -r app\build\outputs\apk\debug\app-debug.apk
echo.
echo Done! Look for "GitHub User Search" app on your emulator
pause
