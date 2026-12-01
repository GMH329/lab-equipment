@echo off
chcp 65001 >nul
title 实验室设备借用系统 - 一键启动
echo ============================================
echo   实验室设备借用系统  一键启动
echo ============================================
echo.

set JAVA_HOME=C:\dev\jdk-21.0.13.1+2
set PATH=%JAVA_HOME%\bin;%PATH%

if not exist "%JAVA_HOME%\bin\java.exe" (
    echo [错误] 没找到 JDK 21：%JAVA_HOME%
    echo 请先修改本文件里的 JAVA_HOME 变量，指向你的 JDK 21 目录。
    pause
    exit /b 1
)

echo [1/2] 正在启动后端（Spring Boot + H2 内存库，端口 8080）...
start "后端-8080" cmd /k "cd /d %~dp0backend && mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local"

echo       等待后端启动，约 20 秒...
timeout /t 20 /nobreak >nul

echo [2/2] 正在启动前端（Vite，端口 5173）...
start "前端-5173" cmd /k "cd /d %~dp0frontend && npm run dev"

echo       等待前端启动，约 8 秒...
timeout /t 8 /nobreak >nul

echo.
echo 正在打开浏览器 http://localhost:5173
echo 登录账号：admin    密码：123456
echo.
echo 关闭本窗口不会停止服务，需要停止请关掉那两个黑窗口。
start http://localhost:5173
pause
