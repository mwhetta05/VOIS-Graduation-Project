@echo off
echo ========================================
echo GitHub Upload Script for VOIS Project
echo ========================================
echo.

REM Check if Git is installed
git --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Git is not installed!
    echo Please install Git from: https://git-scm.com/download/win
    pause
    exit /b 1
)

echo Git is installed!
echo.

REM Prompt for GitHub username
set /p GITHUB_USERNAME="Enter your GitHub username: "
echo.

REM Initialize git if not already initialized
if not exist ".git" (
    echo Initializing Git repository...
    git init
    echo.
)

REM Add all files
echo Adding all files...
git add .
echo.

REM Create commit
echo Creating commit...
git commit -m "Initial commit: GitHub User Search Android App - VOIS Graduate Program"
echo.

REM Add remote (will fail if already exists, that's ok)
echo Adding GitHub remote...
git remote add origin https://github.com/%GITHUB_USERNAME%/VOIS-Graduation-Project.git 2>nul
if %errorlevel% neq 0 (
    echo Remote already exists, updating URL...
    git remote set-url origin https://github.com/%GITHUB_USERNAME%/VOIS-Graduation-Project.git
)
echo.

REM Rename branch to main
echo Setting branch to main...
git branch -M main
echo.

REM Push to GitHub
echo Pushing to GitHub...
echo You may be prompted for GitHub login credentials.
echo.
git push -u origin main

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo SUCCESS! Project uploaded to GitHub!
    echo ========================================
    echo.
    echo View your repository at:
    echo https://github.com/%GITHUB_USERNAME%/VOIS-Graduation-Project
    echo.
) else (
    echo.
    echo ========================================
    echo ERROR: Failed to push to GitHub
    echo ========================================
    echo.
    echo Make sure you:
    echo 1. Created the repository on GitHub first
    echo 2. Named it exactly: VOIS-Graduation-Project
    echo 3. Have internet connection
    echo 4. Have the correct GitHub username
    echo.
)

pause
