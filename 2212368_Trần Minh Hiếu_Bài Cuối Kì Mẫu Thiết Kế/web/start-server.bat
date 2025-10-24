@echo off
chcp 65001 >nul
title HieuTech Store - Web Server
color 0A

echo.
echo ========================================================================
echo              🚀 HIEUTECH STORE - WEB APPLICATION 🚀
echo ========================================================================
echo.
echo  Dự án: Hệ thống Thanh toán với Strategy Design Pattern
echo  Sinh viên: Trần Minh Hiếu - MSSV: 2212368
echo.
echo ========================================================================
echo.

REM ====================================================================
REM BƯỚC 1: KIỂM TRA PYTHON
REM ====================================================================
echo [Bước 1/4] Đang kiểm tra Python...
echo.

python --version >nul 2>&1
if %errorlevel% neq 0 (
    color 0C
    echo ❌ LỖI: Python chưa được cài đặt!
    echo.
    echo ⚠️  Vui lòng cài đặt Python để sử dụng phương pháp này.
    echo.
    echo 📥 Tải Python tại: https://www.python.org/downloads/
    echo 💡 Lưu ý: Khi cài đặt, hãy tích vào "Add Python to PATH"
    echo.
    echo ═══════════════════════════════════════════════════════════════════
    echo.
    echo 💡 HOẶC SỬ DỤNG CÁCH 2: LIVE SERVER TRONG VS CODE
    echo.
    echo    Cách 2 đơn giản hơn và không cần cài Python:
    echo.
    echo    1. Mở VS Code với thư mục "web"
    echo    2. Mở file "index.html"
    echo    3. Nhấn nút "Go Live" ở góc phải dưới màn hình
    echo    4. Trình duyệt sẽ tự động mở ứng dụng
    echo.
    echo ═══════════════════════════════════════════════════════════════════
    echo.
    pause
    exit /b 1
)

for /f "tokens=2" %%i in ('python --version 2^>^&1') do set PYTHON_VERSION=%%i
echo ✅ Đã tìm thấy Python version: %PYTHON_VERSION%
echo.

REM ====================================================================
REM BƯỚC 2: KIỂM TRA CỔNG 8000
REM ====================================================================
echo [Bước 2/4] Kiểm tra cổng 8000...
echo.

netstat -ano | findstr ":8000" >nul 2>&1
if %errorlevel% equ 0 (
    echo ⚠️  Cổng 8000 đang được sử dụng bởi chương trình khác!
    echo.
    echo 💡 Đang tìm cổng khả dụng...
    
    REM Thử cổng 8001
    netstat -ano | findstr ":8001" >nul 2>&1
    if %errorlevel% equ 0 (
        set PORT=8080
        echo ✅ Sẽ sử dụng cổng: 8080
    ) else (
        set PORT=8001
        echo ✅ Sẽ sử dụng cổng: 8001
    )
) else (
    set PORT=8000
    echo ✅ Cổng 8000 khả dụng
)
echo.

REM ====================================================================
REM BƯỚC 3: CHUYỂN ĐẾN THỦ MỤC WEB
REM ====================================================================
echo [Bước 3/4] Chuẩn bị khởi động server...
echo.

cd /d "%~dp0"
if exist "index.html" (
    echo ✅ Đã tìm thấy file index.html
) else (
    color 0C
    echo ❌ Không tìm thấy file index.html trong thư mục này!
    echo.
    pause
    exit /b 1
)
echo.

REM ====================================================================
REM BƯỚC 4: KHỞI ĐỘNG SERVER
REM ====================================================================
echo [Bước 4/4] 🚀 Đang khởi động HTTP Server...
echo.
echo ========================================================================
echo                        ✅ SERVER ĐÃ KHỞI ĐỘNG!
echo ========================================================================
echo.
echo  📡 Server đang chạy tại:
echo.
echo     🌐 URL: http://localhost:%PORT%
echo     🌐 IP:  http://127.0.0.1:%PORT%
echo.
echo ========================================================================
echo.
echo  📋 HƯỚNG DẪN SỬ DỤNG:
echo.
echo  1️⃣  Mở trình duyệt (Chrome, Edge, Firefox)
echo  2️⃣  Truy cập: http://localhost:%PORT%
echo  3️⃣  Ứng dụng sẽ tự động chuyển đến trang đăng nhập
echo.
echo  👤 Tài khoản demo:
echo     - Username: admin    Password: admin123
echo     - Username: user     Password: user123
echo.
echo ========================================================================
echo.
echo  ⚠️  Để DỪNG server: Nhấn CTRL + C trong cửa sổ này
echo.
echo ========================================================================
echo.

REM Mở trình duyệt tự động
timeout /t 2 /nobreak >nul
start http://localhost:%PORT%

REM Khởi động Python HTTP Server
python -m http.server %PORT%

REM Nếu server bị dừng
echo.
echo ========================================================================
echo  ⚠️  Server đã dừng!
echo ========================================================================
echo.
pause
