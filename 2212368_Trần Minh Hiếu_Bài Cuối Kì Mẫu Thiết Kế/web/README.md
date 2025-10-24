## 🚀 HƯỚNG DẪN CHẠY DỰ ÁN

Đây là dự án bài tập lớn môn **Mẫu Thiết Kế (Design Pattern)**, minh họa cách áp dụng **Strategy Pattern** vào một hệ thống thanh toán thực tế.- Không cần cài đặt

### Yêu cầu trước khi bắt đầu:

- **Visual Studio Code** (bắt buộc)- Không cần Maven, Spring Boot

- **Python 3.x** (nếu dùng cách chạy thứ 2)

- Trình duyệt: Chrome, Edge, hoặc Firefox### Mục tiêu của dự án:- Chỉ cần mở HTML là chạy



---- Xây dựng hệ thống thanh toán linh hoạt, hỗ trợ nhiều phương thức (Credit Card, PayPal, MoMo)



## ⚡ CÁCH 1: CHẠY BẰNG "GO LIVE" (KHUYẾN NGHỊ)- Áp dụng Strategy Pattern để dễ dàng thêm/thay đổi phương thức thanh toán---



Đây là cách đơn giản nhất, không cần cài Python!- Có giao diện web đẹp mắt, dễ sử dụng



### Các bước thực hiện:- Tích hợp database đơn giản để lưu trữ và thống kê## CẤU TRÚC DATABASE



**Bước 1: Mở VS Code**

- Mở Visual Studio Code

- Vào `File` → `Open Folder`---### 1. Products (Sản phẩm)

- Chọn thư mục: `web` trong dự án này

- id: ID sản phẩm

**Bước 2: Cài Extension Live Server (chỉ làm 1 lần)**

- Vào tab Extensions (Ctrl + Shift + X)## 🚀 HƯỚNG DẪN CHẠY DỰ ÁN- name: Tên sản phẩm

- Tìm "Live Server" của tác giả Ritwick Dey

- Click Install- description: Mô tả

- Khởi động lại VS Code nếu cần

### Yêu cầu trước khi bắt đầu:- price: Giá

**Bước 3: Mở file index.html (QUAN TRỌNG!)**

- Trong Explorer, click vào file **`index.html`** (không phải file khác!)- **Visual Studio Code** (bắt buộc)- stock: Tồn kho

- Hoặc mở bất kỳ file .html nào trong thư mục web

- **Python 3.x** (nếu dùng cách chạy thứ 2)- category: Danh mục

**Bước 4: Click nút "Go Live"**

- Nhìn xuống **thanh status bar** ở góc phải dưới cùng- Trình duyệt: Chrome, Edge, hoặc Firefox- active: Trạng thái

- Click vào nút **"Go Live"**

- Trình duyệt sẽ tự động mở trang `index.html`

- Sau đó tự động chuyển đến trang đăng nhập

---### 2. Orders (Đơn hàng)

**Bước 5: Đăng nhập**

- Trang login sẽ hiện ra- id: ID đơn hàng

- Nhập tài khoản mặc định:

  - **Tên đăng nhập:** hieu## ⚡ CÁCH 1: CHẠY BẰNG "GO LIVE" (KHUYẾN NGHỊ)- orderNumber: Mã đơn hàng

  - **Mật khẩu:** 123456

- Hoặc click "Đăng ký tài khoản mới" để tạo tài khoản- customerName: Tên khách hàng



### Lưu ý:Đây là cách đơn giản nhất, không cần cài Python!- customerEmail: Email

- ✅ Tự động reload khi sửa code

- ✅ Port mặc định: 5500- items: Danh sách sản phẩm

- ✅ Để dừng: Click lại "Go Live" (hoặc đóng VS Code)

- ⚠️ **Luôn bắt đầu từ `index.html`**, không mở trực tiếp các trang khác!### Các bước thực hiện:- totalAmount: Tổng tiền



---- status: Trạng thái (PENDING, COMPLETED)



## 🖥️ CÁCH 2: CHẠY BẰNG FILE BAT (CHO WINDOWS)**Bước 1: Mở VS Code**- createdAt: Ngày tạo



Cách này chạy bằng Python HTTP Server và **TỰ ĐỘNG MỞ ĐÚNG TRANG INDEX**.- Mở Visual Studio Code



### Các bước thực hiện:- Vào `File` → `Open Folder`### 3. Transactions (Giao dịch thanh toán)



**Bước 1: Kiểm tra Python**- Chọn thư mục: `web` trong dự án này- id: ID giao dịch

- Mở Command Prompt

- Gõ: `python --version`- orderId: ID đơn hàng

- Nếu chưa có Python, tải tại: https://www.python.org/downloads/

- **Quan trọng:** Tick vào "Add Python to PATH" khi cài!**Bước 2: Cài Extension Live Server (chỉ làm 1 lần)**- orderNumber: Mã đơn hàng



**Bước 2: Chạy server**- Vào tab Extensions (Ctrl + Shift + X)- amount: Số tiền

- Vào thư mục `web`

- Double-click file: **start-server.bat**- Tìm "Live Server" của tác giả Ritwick Dey- paymentStrategy: Strategy đã dùng (CreditCard, PayPal, MoMo)

- Cửa sổ Command Prompt sẽ mở

- Server tự động khởi động- Click Install- status: Trạng thái (SUCCESS, FAILED)

- Trình duyệt tự động mở trang **index.html** (đúng luồng!)

- Khởi động lại VS Code nếu cần- customerName: Tên khách hàng

**Bước 3: Sử dụng**

- Trang index.html sẽ tự động redirect đến login.html- createdAt: Thời gian

- Đăng nhập với tài khoản: hieu / 123456

- Hoặc đăng ký tài khoản mới**Bước 3: Mở file login.html**



### Lưu ý:- Trong Explorer, click vào file `login.html`---

- ⚠️ **KHÔNG ĐÓNG** cửa sổ Command Prompt khi đang dùng!

- Port: 8080

- Để dừng: Nhấn Ctrl + C hoặc đóng cửa sổ

- ✅ File .bat đã được cấu hình để mở đúng index.html**Bước 4: Click nút "Go Live"**## TÍNH NĂNG



---- Nhìn xuống **thanh status bar** ở góc phải dưới cùng



## 👤 TÀI KHOẢN MẶC ĐỊNH- Click vào nút **"Go Live"**### Quản lý sản phẩm



### Tài khoản User (Vào Shop - Mua hàng):- Trình duyệt sẽ tự động mở!- Lấy tất cả sản phẩm: getAllProducts()

```

Tên đăng nhập: hieu- Lấy theo ID: getProductById(id)

Mật khẩu: 123456

```**Bước 5: Đăng nhập**- Lấy theo category: getProductsByCategory(category)



### Tài khoản Admin (Vào Database Dashboard - Quản lý):- Trang login sẽ hiện ra- Thêm sản phẩm: addProduct(product)

```

Tên đăng nhập: admin- Nhập tài khoản mặc định:- Cập nhật: updateProduct(id, updates)

Mật khẩu: admin123

```  - **Tên đăng nhập:** hieu- Giảm tồn kho: decreaseStock(productId, quantity)



**Lưu ý:** Tài khoản `hieu/123456` được tự động tạo khi lần đầu mở trang login!  - **Mật khẩu:** 123456



---- Hoặc click "Đăng ký tài khoản mới" để tạo tài khoản### Quản lý đơn hàng



## 🌊 LUỒNG HOẠT ĐỘNG CỦA DỰ ÁN (QUAN TRỌNG!)- Tạo đơn: createOrder(orderData)



### ⚠️ ĐIỂM KHỞI ĐẦU - ĐỌC KỸ PHẦN NÀY!### Lưu ý:- Lấy đơn: getOrderById(id)



**Dự án LUÔN LUÔN bắt đầu từ `index.html`**, không phải trang nào khác!- ✅ Tự động reload khi sửa code- Lấy tất cả: getAllOrders()



```- ✅ Port mặc định: 5500- Cập nhật trạng thái: updateOrderStatus(orderId, status)

🚀 Khởi động (Go Live hoặc start-server.bat)

   ↓- ✅ Để dừng: Click lại "Go Live" (hoặc đóng VS Code)

📄 index.html (trang đầu tiên - tự động redirect)

   ↓ (chuyển hướng sau 0 giây)### Quản lý giao dịch

🔐 login.html (trang đăng nhập)

   ↓---- Lưu giao dịch: saveTransaction(transactionData)

👤 User → shop.html (Mua hàng)

👨‍💼 Admin → database-dashboard.html (Quản lý)- Lấy tất cả: getAllTransactions()

```

## 🖥️ CÁCH 2: CHẠY BẰNG FILE BAT (CHO WINDOWS)- Lấy theo strategy: getTransactionsByStrategy(strategy)

### ✅ ĐÚNG:

- Mở `index.html` bằng Go Live

- Chạy `start-server.bat` (tự động mở index.html)

- Truy cập: `http://localhost:5500/index.html`Cách này chạy bằng Python HTTP Server.### Thống kê



### ❌ SAI:- Thống kê Strategy: getStrategyStatistics()

- Mở trực tiếp `shop.html` → Sẽ thiếu dữ liệu

- Mở trực tiếp `payment.html` → Không có sản phẩm trong giỏ### Các bước thực hiện:- Sản phẩm bán chạy: getBestSellingProducts()

- Mở trực tiếp `database-dashboard.html` → Sẽ bị redirect về login.html (bảo mật)

- Tổng doanh thu: getTotalRevenue()

---

**Bước 1: Kiểm tra Python**

## 🔒 BẢO MẬT & PHÂN QUYỀN

- Mở Command Prompt---

### Hệ thống bảo mật 3 lớp:

- Gõ: `python --version`

**Lớp 1: Redirect tự động từ index.html**

- Trang chủ tự động chuyển đến login- Nếu chưa có Python, tải tại: https://www.python.org/downloads/## DỮ LIỆU MẪU

- Đảm bảo người dùng luôn đăng nhập trước

- **Quan trọng:** Tick vào "Add Python to PATH" khi cài!

**Lớp 2: Kiểm tra quyền khi load trang**

- `database-dashboard.html` có script kiểm tra **NGAY LẬP TỨC**13 sản phẩm được tạo tự động:

- Nếu chưa đăng nhập hoặc không phải admin → redirect về login

- Không thể bypass bằng cách mở trực tiếp URL**Bước 2: Chạy server**



**Lớp 3: Session management**- Vào thư mục `web`1. Laptop Gaming ROG Strix G15 - 35,000,000đ

- Lưu trạng thái đăng nhập trong localStorage

- Phân quyền: `userRole = 'admin'` hoặc `'user'`- Double-click file: **start-server.bat**2. MacBook Pro 14" M3 - 45,000,000đ

- Logout sẽ xóa toàn bộ session

- Cửa sổ Command Prompt sẽ mở3. Dell XPS 13 Plus - 32,000,000đ

---

- Server tự động khởi động4. LG UltraGear 27" Gaming Monitor - 8,500,000đ

## 📂 CẤU TRÚC DỰ ÁN

- Trình duyệt tự động mở trang login5. Samsung Odyssey G7 32" - 15,000,000đ

```

2212368_Trần Minh Hiếu_Bài Cuối Kì Mẫu Thiết Kế/6. Logitech MX Master 3S - 2,500,000đ

│

├── src/                          # Code Java (Console)**Bước 3: Sử dụng**7. Razer DeathAdder V3 Pro - 3,500,000đ

│   └── com/hieu/designpattern/

│       ├── main/- Đăng nhập với tài khoản: hieu / 1234568. Keychron K8 Pro - 3,200,000đ

│       │   └── Main.java         # Chương trình Console chính

│       └── strategy/- Hoặc đăng ký tài khoản mới9. Corsair K70 RGB Pro - 3,500,000đ

│           ├── CreditCardPayment.java

│           ├── PaypalPayment.java10. Sony WH-1000XM5 - 8,500,000đ

│           ├── MoMoPayment.java

│           ├── PaymentStrategy.java### Lưu ý:11. Samsung 990 PRO 2TB - 6,500,000đ

│           ├── ShoppingCart.java

│           └── Item.java- ⚠️ **KHÔNG ĐÓNG** cửa sổ Command Prompt khi đang dùng!12. WD Black SN850X 1TB - 3,500,000đ

│

├── web/                          # Phiên bản Web- Port: 808013. Blue Yeti USB Microphone - 3,200,000đ

│   ├── index.html               # ⭐ TRANG KHỞI ĐẦU (bắt buộc mở đầu tiên!)

│   ├── login.html               # Trang đăng nhập/đăng ký- Để dừng: Nhấn Ctrl + C hoặc đóng cửa sổ

│   ├── shop.html                # Trang mua sắm (User)

│   ├── payment.html             # Trang thanh toán (Strategy Pattern)---

│   ├── database-dashboard.html  # Dashboard Admin (chỉ admin)

│   ├── simple-database.js       # Database engine (localStorage)---

│   ├── start-server.bat         # File chạy server (mở index.html)

│   └── README.md                # File này## CÁCH SỬ DỤNG

│

├── doc.txt                       # Báo cáo chi tiết## 👤 TÀI KHOẢN MẶC ĐỊNH

├── doc2.txt                      # Hướng dẫn sử dụng

└── pom.xml                       # Maven config (Java project)### 1. Truy cập Dashboard

```

### Tài khoản User (Vào Shop - Mua hàng):

---

```Chạy server:

## 🎯 CHI TIẾT LUỒNG HOẠT ĐỘNG

Tên đăng nhập: hieu```

### 1. Khởi động:

```Mật khẩu: 123456cd web

Bắt đầu → index.html

   ↓```python -m http.server 8080

Hiển thị loading animation

   ↓```

Tự động redirect sau 0 giây → login.html

```### Tài khoản Admin (Vào Database Dashboard - Quản lý):



### 2. Trang Login (login.html):```Mở trình duyệt:

```

login.htmlTên đăng nhập: admin```

   ├─→ Khi load: Tự động tạo tài khoản hieu/123456 (nếu chưa có)

   │Mật khẩu: admin123http://localhost:8080/database-dashboard.html

   ├─→ Đăng nhập:

   │   ├─→ [hieu/123456] → Lưu userRole='user' → Redirect: shop.html``````

   │   ├─→ [admin/admin123] → Lưu userRole='admin' → Redirect: database-dashboard.html

   │   └─→ [Tài khoản đã đăng ký] → userRole='user' → shop.html

   │

   └─→ Đăng ký mới:---Đăng nhập:

       ├─→ Nhập: Username, Password, Confirm Password

       ├─→ Nhập OTP: 123456 (mã cố định)```

       ├─→ Lưu vào localStorage.registeredUsers

       └─→ Tự động fill form đăng nhập## 📂 CẤU TRÚC DỰ ÁNUsername: admin

```

Password: admin123

### 3. Trang Shop (shop.html) - Chỉ User:

`````````

shop.html

   ├─→ Kiểm tra đăng nhập (nếu chưa → redirect login)2212368_Trần Minh Hiếu_Bài Cuối Kì Mẫu Thiết Kế/

   │

   ├─→ Hiển thị 13 sản phẩm công nghệ:│### 2. Sử dụng trong Code

   │   • Laptop Dell XPS 15

   │   • Mouse Logitech MX Master├── src/                          # Code Java (Console)

   │   • Keyboard Keychron K2

   │   • Monitor LG UltraWide│   └── com/hieu/designpattern/```javascript

   │   • ... và 9 sản phẩm khác

   ││       ├── main/// Load database

   ├─→ Thêm vào giỏ hàng:

   │   • Click "Thêm vào giỏ"│       │   └── Main.java         # Chương trình Console chínhconst db = window.HieuTechDB;

   │   • Lưu vào localStorage.cart

   │   • Cập nhật badge số lượng│       └── strategy/

   │

   ├─→ Xem giỏ hàng:│           ├── CreditCardPayment.java// Lấy sản phẩm

   │   • Hiển thị modal giỏ hàng

   │   • Tính tổng tiền tự động│           ├── PaypalPayment.javaconst products = db.getAllProducts();

   │   • Xóa sản phẩm nếu muốn

   ││           ├── MoMoPayment.java

   └─→ Thanh toán:

       • Click "Thanh toán"│           ├── PaymentStrategy.java// Tạo đơn hàng

       • Redirect: payment.html (mang theo giỏ hàng)

```│           ├── ShoppingCart.javaconst order = db.createOrder({



### 4. Trang Payment (payment.html) - Strategy Pattern:│           └── Item.java    customerName: "Trần Minh Hiếu",

```

payment.html│    items: [{productId: 1, quantity: 2, price: 35000000}],

   ├─→ Hiển thị giỏ hàng từ localStorage

   │├── web/                          # Phiên bản Web    totalAmount: 70000000

   ├─→ Chọn Strategy thanh toán:

   │   ├─→ [Credit Card Strategy]│   ├── index.html               # Trang chủ (auto redirect)});

   │   │   • Nhập: Tên chủ thẻ

   │   │   • Nhập: Số thẻ (16 số)│   ├── login.html               # Trang đăng nhập/đăng ký

   │   │   • Nhập: CVV (3 số)

   │   │   • Nhập: Ngày hết hạn (MM/YY)│   ├── shop.html                # Trang mua sắm// Lưu giao dịch với Strategy Pattern

   │   │

   │   ├─→ [PayPal Strategy]│   ├── payment.html             # Trang thanh toánconst transaction = db.saveTransaction({

   │   │   • Nhập: Email PayPal

   │   │   • Nhập: Password│   ├── database-dashboard.html  # Dashboard Admin    orderId: order.id,

   │   │

   │   └─→ [MoMo Strategy]│   ├── simple-database.js       # Database engine    orderNumber: order.orderNumber,

   │       • Nhập: Số điện thoại (10 số)

   ││   ├── start-server.bat         # File chạy server    amount: order.totalAmount,

   ├─→ Xử lý thanh toán:

   │   • Validate thông tin│   └── README.md                # File này    paymentStrategy: "CreditCard", // hoặc PayPal, MoMo

   │   • Tạo Order ID unique

   │   • Lưu order vào localStorage.orders│    status: "SUCCESS",

   │   • Lưu transaction vào localStorage.transactions

   │   • Ghi nhận Strategy đã dùng├── doc.txt                       # Báo cáo chi tiết    customerName: order.customerName

   │

   └─→ Hiển thị kết quả:├── doc2.txt                      # Hướng dẫn sử dụng});

       • Alert thành công

       • Xóa giỏ hàng└── .gitignore                    # Git ignore file

       • Option: Quay lại Shop hoặc Xem Dashboard (admin)

``````// Thống kê Strategy



### 5. Database Dashboard (database-dashboard.html) - Chỉ Admin:const stats = db.getStrategyStatistics();

```

database-dashboard.html---console.log(stats);

   ├─→ Kiểm tra bảo mật (NGAY LẬP TỨC khi load):

   │   • if (!isLoggedIn || userRole !== 'admin')```

   │   • → Alert + Redirect: login.html

   │   • → KHÔNG thể bypass!## 🌊 LUỒNG HOẠT ĐỘNG CỦA DỰ ÁN

   │

   ├─→ Thống kê tổng quan:---

   │   • Tổng số sản phẩm

   │   • Tổng số đơn hàng### 1. Khởi động:

   │   • Tổng doanh thu

   │   • Số giao dịch```## STRATEGY PATTERN INTEGRATION

   │

   ├─→ Biểu đồ Strategy Pattern:Bắt đầu → index.html

   │   • Cột Credit Card: X giao dịch

   │   • Cột PayPal: Y giao dịch   ↓### Cách hoạt động:

   │   • Cột MoMo: Z giao dịch

   │   • Minh họa Strategy Pattern thực tếTự động redirect → login.html

   │

   ├─→ Danh sách sản phẩm:```1. Khách hàng chọn sản phẩm và thanh toán

   │   • Table 13 sản phẩm

   │   • ID, Tên, Giá, Mô tả2. Chọn Strategy thanh toán: CreditCard, PayPal, hoặc MoMo

   │

   ├─→ Danh sách đơn hàng:### 2. Đăng nhập/Đăng ký:3. Hệ thống xử lý thanh toán qua Strategy đã chọn

   │   • Order ID, Username, Tổng tiền, Ngày

   │   • Chi tiết sản phẩm trong đơn```4. Lưu giao dịch vào database kèm thông tin Strategy

   │

   ├─→ Lịch sử giao dịch:login.html5. Có thể thống kê: Strategy nào được dùng nhiều nhất?

   │   • Transaction ID

   │   • Strategy đã dùng   ├─→ Đăng nhập

   │   • Số tiền

   │   • Thời gian   │   ├─→ [hieu/123456] → Shop (Mua hàng)

   │

   └─→ Thao tác:   │   ├─→ [admin/admin123] → Database Dashboard (Quản lý)## QUẢN LÝ DATABASE

       • Export Database (JSON file)

       • Reset Database (xóa orders + transactions)   │   └─→ [Tài khoản đã đăng ký] → Shop

       • Logout

```   │### Xem trong Console (F12)



---   └─→ Đăng ký mới



## 💾 HỆ THỐNG DATABASE       ├─→ Nhập: Username, Password, Confirm Password, OTP (123456)```javascript



Dự án sử dụng **localStorage** làm database đơn giản (file `simple-database.js`).       ├─→ Lưu vào localStoragedb.getAllProducts();        // Xem sản phẩm



### Dữ liệu được lưu trữ:       └─→ Tự động fill form đăng nhậpdb.getAllOrders();          // Xem đơn hàng



**1. registeredUsers** (Array):```db.getAllTransactions();    // Xem giao dịch

```javascript

[db.getStrategyStatistics(); // Thống kê Strategy

  {

    username: "hieu",### 3. Trang Shop (User):```

    password: "123456"

  },```

  {

    username: "user2",shop.html### Export Database

    password: "password2"

  }   ├─→ Xem sản phẩm (13 sản phẩm mẫu)

]

```   ├─→ Thêm vào giỏ hàng```javascript



**2. products** (Array) - 13 sản phẩm mẫu:   ├─→ Xem giỏ hàngdb.exportDatabase();

```javascript

[   └─→ Thanh toán → payment.html// Tải file JSON về máy

  {

    id: 1,``````

    name: "Laptop Dell XPS 15",

    price: 35000000,

    description: "Laptop cao cấp...",

    image: "..."### 4. Trang Payment:### Reset Database

  },

  // ... 12 sản phẩm khác```

]

```payment.html```javascript



**3. orders** (Array):   ├─→ Chọn Strategy:db.resetDatabase();

```javascript

[   │   ├─→ Credit Card (Nhập: Tên, Số thẻ, CVV, Ngày hết hạn)// Về trạng thái ban đầu (13 sản phẩm mẫu)

  {

    orderId: "ORD-1729756800000",   │   ├─→ PayPal (Nhập: Email, Password)```

    username: "hieu",

    items: [...],   │   └─→ MoMo (Nhập: Số điện thoại)

    total: 35000000,

    paymentMethod: "Credit Card",   │### Xóa Database

    date: "2025-10-24T10:30:00"

  }   ├─→ Xử lý thanh toán

]

```   ├─→ Lưu giao dịch vào database```javascript



**4. transactions** (Array):   └─→ Hiển thị kết quảdb.clearDatabase();

```javascript

[```// Xóa hết, reload trang sẽ tạo mới

  {

    transactionId: "TXN-1729756800000",```

    orderId: "ORD-1729756800000",

    strategy: "CreditCard",### 5. Database Dashboard (Admin):

    amount: 35000000,

    timestamp: "2025-10-24T10:30:00"```---

  }

]database-dashboard.html

```

   ├─→ Kiểm tra quyền (chỉ admin)## ƯU ĐIỂM

### Tài khoản mặc định:

- Khi lần đầu mở `login.html`, hàm `initializeDefaultAccount()` tự động chạy   ├─→ Thống kê tổng quan

- Kiểm tra nếu chưa có user `hieu` → Tạo mới

- Lưu vào `localStorage.registeredUsers`   ├─→ Biểu đồ Strategy Pattern### Phù hợp cho:



---   ├─→ Danh sách sản phẩm- Dự án học tập



## 🎯 TÍNH NĂNG NỔI BẬT   ├─→ Danh sách đơn hàng- Demo nhanh



### ✨ Đăng nhập/Đăng ký:   ├─→ Lịch sử giao dịch- Prototype

- Tài khoản mặc định: hieu/123456 (tự động tạo)

- Đăng ký tài khoản mới với OTP (123456)   └─→ Export/Reset database- Minh họa Design Pattern

- Phân quyền: Admin / User

- Session management với localStorage```- Không cần backend phức tạp



### 🛍️ Mua sắm:

- 13 sản phẩm công nghệ (Laptop, Mouse, Keyboard, Monitor...)

- Thêm/xóa sản phẩm trong giỏ------

- Tính tổng tiền tự động

- Giỏ hàng lưu trong localStorage

- Badge hiển thị số lượng sản phẩm

## 💾 HỆ THỐNG DATABASE## HẠN CHẾ

### 💳 Thanh toán (Strategy Pattern):

- **Credit Card Strategy**: Nhập thông tin thẻ (Tên, Số thẻ, CVV, Expiry)

- **PayPal Strategy**: Đăng nhập tài khoản PayPal (Email, Password)

- **MoMo Strategy**: Nhập số điện thoạiDự án sử dụng **localStorage** làm database đơn giản.### localStorage có giới hạn:

- Dễ dàng thêm Strategy mới (Open/Closed Principle)

- Lưu lại Strategy đã dùng cho thống kê- Dung lượng: 5-10MB



### 📊 Dashboard Admin:### Dữ liệu được lưu trữ:- Chỉ lưu string (JSON)

- Thống kê tổng quan (Sản phẩm, Đơn hàng, Doanh thu, Giao dịch)

- Biểu đồ Strategy Pattern (Chart.js)- **registeredUsers**: Danh sách tài khoản đã đăng ký- Không có query phức tạp như SQL

- Quản lý sản phẩm, đơn hàng, giao dịch

- Export database (JSON file)- **products**: 13 sản phẩm mẫu- Dữ liệu có thể bị xóa khi clear cache

- Reset database (giữ sản phẩm, xóa orders + transactions)

- Bảo mật: Chỉ admin mới truy cập được- **orders**: Đơn hàng



---- **transactions**: Lịch sử giao dịch thanh toán### Không dùng cho:



## 🐛 XỬ LÝ LỖI THƯỜNG GẶP- Production application



### ❌ Lỗi 1: Vào trang Dashboard trước khi đăng nhập### Tài khoản mặc định:- Dữ liệu nhạy cảm

**Triệu chứng:** Khi khởi động vào luôn trang thống kê  

**Nguyên nhân:** Mở nhầm file hoặc bookmark cũ  - Khi lần đầu chạy, tự động tạo tài khoản: `hieu/123456`- Hàng triệu records

**Giải pháp:**

1. ✅ **Luôn bắt đầu từ `index.html`** (không phải file khác!)- Tài khoản này được lưu vào localStorage- Multi-user system

2. Chạy `start-server.bat` → Tự động mở đúng index.html

3. Hoặc Go Live với file `index.html`- Có thể đăng ký thêm tài khoản mới

4. Xóa bookmark cũ nếu có

5. Hệ thống đã có bảo mật: database-dashboard.html sẽ tự động redirect về login nếu chưa đăng nhập



### ❌ Lỗi 2: Không thấy nút "Go Live"---

**Nguyên nhân:** Chưa cài Extension  

**Giải pháp:**## 🎯 TÍNH NĂNG NỔI BẬT

1. Vào Extensions (Ctrl + Shift + X)

2. Tìm "Live Server" của Ritwick Dey### ✨ Đăng nhập/Đăng ký:

3. Install- Tài khoản mặc định: hieu/123456

4. Restart VS Code- Đăng ký tài khoản mới với OTP

5. Mở file `index.html` → Nhìn xuống thanh dưới → Click "Go Live"- Phân quyền: Admin / User

- Session management

### ❌ Lỗi 3: Python not found

**Nguyên nhân:** Python chưa cài hoặc chưa có trong PATH  ### 🛍️ Mua sắm:

**Giải pháp:**- 13 sản phẩm công nghệ (Laptop, Mouse, Keyboard...)

1. Tải Python: https://www.python.org/downloads/- Thêm/xóa sản phẩm trong giỏ

2. Khi cài đặt, **TICK VÀO** "Add Python to PATH"- Tính tổng tiền tự động

3. Restart máy tính- Giỏ hàng lưu trong localStorage

4. **Hoặc dùng Cách 1** (Go Live) - không cần Python!

### 💳 Thanh toán (Strategy Pattern):

### ❌ Lỗi 4: Port 8080 đã được sử dụng- **Credit Card**: Nhập thông tin thẻ

**Nguyên nhân:** Chương trình khác đang dùng port  - **PayPal**: Đăng nhập tài khoản

**Giải pháp:**- **MoMo**: Nhập số điện thoại

1. Đóng chương trình đang dùng port 8080- Dễ dàng thêm Strategy mới

2. **Hoặc dùng Cách 1** (Go Live) - port 5500

### 📊 Dashboard Admin:

### ❌ Lỗi 5: Không đăng nhập được- Thống kê tổng quan

**Nguyên nhân:** Nhập sai tài khoản  - Biểu đồ Strategy nào được dùng nhiều

**Giải pháp:**- Quản lý sản phẩm, đơn hàng

- Tài khoản mặc định: **hieu** / **123456** (chữ thường, không dấu)- Export database (JSON)

- Admin: **admin** / **admin123**- Reset database

- Hoặc đăng ký tài khoản mới (OTP: 123456)

- Kiểm tra Caps Lock---



### ❌ Lỗi 6: Giỏ hàng bị mất## 🐛 XỬ LÝ LỖI THƯỜNG GẶP

**Nguyên nhân:** Xóa localStorage hoặc dùng Incognito  

**Giải pháp:**### Lỗi 1: Không thấy nút "Go Live"

- Không dùng chế độ Incognito/Private**Nguyên nhân:** Chưa cài Extension  

- Không xóa browser cache**Giải pháp:**

- Không dùng "Clear browsing data"1. Vào Extensions (Ctrl + Shift + X)

2. Tìm "Live Server"

### ❌ Lỗi 7: Dashboard không hiển thị dữ liệu3. Install

**Nguyên nhân:** Chưa có giao dịch nào  4. Restart VS Code

**Giải pháp:**

1. Đăng xuất admin### Lỗi 2: Python not found

2. Đăng nhập user (hieu/123456)**Nguyên nhân:** Python chưa cài hoặc chưa có trong PATH  

3. Mua vài sản phẩm**Giải pháp:**

4. Thanh toán1. Tải Python: https://www.python.org/downloads/

5. Quay lại dashboard → Có dữ liệu2. Khi cài đặt, tick vào "Add Python to PATH"

3. Restart máy tính

---4. Hoặc dùng Cách 1 (Go Live) - không cần Python!



## 🎓 DESIGN PATTERN ÁP DỤNG### Lỗi 3: Port 8080 đã được sử dụng

**Nguyên nhân:** Chương trình khác đang dùng port  

### Strategy Pattern:**Giải pháp:**

1. Đóng chương trình đang dùng port 8080

**Vấn đề:**2. Hoặc dùng Cách 1 (Go Live) - port 5500

- Hệ thống cần hỗ trợ nhiều phương thức thanh toán

- Mỗi phương thức có logic xử lý khác nhau### Lỗi 4: Không đăng nhập được

- Cần dễ dàng thêm phương thức mới mà không sửa code cũ**Nguyên nhân:** Nhập sai tài khoản  

**Giải pháp:**

**Giải pháp:**- Tài khoản mặc định: **hieu** / **123456** (chữ thường, không dấu)

```- Admin: **admin** / **admin123**

PaymentStrategy (Interface)- Hoặc đăng ký tài khoản mới

   ↑ implements

   ├── CreditCardPayment### Lỗi 5: Giỏ hàng bị mất

   ├── PaypalPayment**Nguyên nhân:** Xóa localStorage hoặc dùng Incognito  

   └── MoMoPayment**Giải pháp:**

- Không dùng chế độ Incognito/Private

ShoppingCart → Sử dụng PaymentStrategy (không cần biết cụ thể)- Không xóa browser cache

```

---

**Cách hoạt động:**

## 🎓 DESIGN PATTERN ÁP DỤNG

1. **Khách hàng chọn sản phẩm** → Thêm vào giỏ

2. **Chọn Strategy** → Credit Card / PayPal / MoMo### Strategy Pattern:

3. **Hệ thống gọi** `strategy.pay(amount)`

4. **Strategy xử lý** theo logic riêng của nó**Vấn đề:**

5. **Kết quả** được lưu vào database- Hệ thống cần hỗ trợ nhiều phương thức thanh toán

- Mỗi phương thức có logic xử lý khác nhau

**Lợi ích:**- Cần dễ dàng thêm phương thức mới

- ✅ Dễ thêm Strategy mới (Open/Closed Principle)

- ✅ Giảm coupling giữa Cart và Payment**Giải pháp:**

- ✅ Code sạch, dễ maintain```

- ✅ Linh hoạt chuyển đổi Strategy runtimePaymentStrategy (Interface)

- ✅ Tuân thủ Single Responsibility Principle   ↑

   ├── CreditCardPayment

**Ví dụ mở rộng:**   ├── PaypalPayment

```javascript   └── MoMoPayment

// Thêm Strategy mới rất đơn giản!

class ZaloPayStrategy {ShoppingCart → Sử dụng PaymentStrategy

    constructor(phoneNumber, pin) {```

        this.phoneNumber = phoneNumber;

        this.pin = pin;**Lợi ích:**

    }- ✅ Dễ thêm Strategy mới (Open/Closed Principle)

    - ✅ Giảm coupling giữa Cart và Payment

    pay(amount) {- ✅ Code sạch, dễ maintain

        // Logic thanh toán ZaloPay- ✅ Linh hoạt chuyển đổi Strategy runtime

        console.log(`Thanh toán ${amount} qua ZaloPay: ${this.phoneNumber}`);

        return true;---

    }

}## 📚 TÀI LIỆU THAM KHẢO



// Sử dụng:### Trong dự án:

const strategy = new ZaloPayStrategy("0987654321", "1234");- **doc.txt**: Báo cáo chi tiết về Strategy Pattern

cart.setPaymentStrategy(strategy);- **doc2.txt**: Hướng dẫn sử dụng đầy đủ

cart.checkout();- **README.md**: File này

```

### Tài liệu ngoài:

---- Strategy Pattern: https://refactoring.guru/design-patterns/strategy

- JavaScript localStorage: https://developer.mozilla.org/en-US/docs/Web/API/Window/localStorage

## 📚 TÀI LIỆU THAM KHẢO

---

### Trong dự án:

- **doc.txt**: Báo cáo chi tiết về Strategy Pattern, UML Diagram, Code Java## 🎬 DEMO VIDEO

- **doc2.txt**: Hướng dẫn sử dụng đầy đủ cho cả Console và Web

- **README.md**: File này (hướng dẫn nhanh)### Kịch bản demo:



### Tài liệu ngoài:**1. Đăng nhập:**

- **Strategy Pattern**: https://refactoring.guru/design-patterns/strategy- Chạy dự án bằng Go Live

- **JavaScript localStorage**: https://developer.mozilla.org/en-US/docs/Web/API/Window/localStorage- Trang login hiện ra

- **Chart.js**: https://www.chartjs.org/ (dùng cho biểu đồ Dashboard)- Đăng nhập: hieu / 123456



---**2. Mua hàng:**

- Thêm Laptop vào giỏ

## 🎬 KỊCH BẢN DEMO- Thêm Mouse vào giỏ

- Xem giỏ hàng

### Kịch bản 1: Demo User (Mua hàng)- Click "Thanh toán"



**1. Khởi động:****3. Thanh toán:**

- Chạy `start-server.bat` hoặc Go Live- Chọn Credit Card

- Trang index.html hiện ra → Tự động chuyển login- Nhập thông tin thẻ

- Thanh toán thành công

**2. Đăng nhập:**

- Username: **hieu****4. Xem thống kê (Admin):**

- Password: **123456**- Đăng xuất

- Click "Đăng nhập"- Đăng nhập: admin / admin123

- Vào Dashboard

**3. Mua hàng:**- Xem biểu đồ Strategy Pattern

- Thấy 13 sản phẩm công nghệ

- Click "Thêm vào giỏ" ở Laptop Dell XPS 15---

- Click "Thêm vào giỏ" ở Mouse Logitech

- Badge giỏ hàng hiện số 2## 👨‍💻 THÔNG TIN SINH VIÊN



**4. Xem giỏ:****Họ và tên:** Trần Minh Hiếu  

- Click icon giỏ hàng**MSSV:** 2212368  

- Thấy 2 sản phẩm đã chọn**Lớp:** 22CTT2  

- Tổng tiền tự động tính**Môn học:** Mẫu Thiết Kế (Design Pattern)  

**Giảng viên hướng dẫn:** [Tên giảng viên]

**5. Thanh toán:**

- Click "Thanh toán"**Ngày hoàn thành:** 24/10/2025

- Chuyển đến trang payment

- Chọn "Credit Card"---

- Nhập:

  - Tên: Tran Minh Hieu## 📧 LIÊN HỆ & HỖ TRỢ

  - Số thẻ: 1234 5678 9012 3456

  - CVV: 123Nếu gặp vấn đề khi chạy dự án:

  - Expiry: 12/25

- Click "Xác nhận thanh toán"1. Đọc kỹ phần "XỬ LÝ LỖI THƯỜNG GẶP" ở trên

- Thành công! ✅2. Kiểm tra lại các bước trong "HƯỚNG DẪN CHẠY DỰ ÁN"

3. Đảm bảo đã cài đủ công cụ cần thiết

### Kịch bản 2: Demo Admin (Xem thống kê)

**Lưu ý:** Dự án này dùng localStorage nên dữ liệu lưu trên browser. Nếu xóa cache hoặc dùng Incognito thì dữ liệu sẽ mất.

**1. Đăng xuất:**

- (Nếu đang đăng nhập user) Click Logout---



**2. Đăng nhập Admin:**##

- Username: **admin**

- Password: **admin123**Dự án **HieuTech Store** đã thành công trong việc:

- Click "Đăng nhập"- ✅ Áp dụng Strategy Pattern vào thực tế

- ✅ Xây dựng hệ thống thanh toán linh hoạt

**3. Vào Dashboard:**- ✅ Tạo giao diện web đẹp, dễ sử dụng

- Tự động chuyển đến database-dashboard.html- ✅ Tích hợp database và thống kê

- Thấy thống kê:- ✅ Phân quyền Admin/User

  - Tổng sản phẩm: 13- ✅ Dễ dàng mở rộng và bảo trì

  - Tổng đơn hàng: 1

  - Tổng doanh thu: XX triệuĐây là một ví dụ điển hình về cách Design Pattern giúp code trở nên linh hoạt và dễ maintain hơn!

  - Số giao dịch: 1

---

**4. Xem biểu đồ Strategy:**

- Biểu đồ cột hiển thị:**🎉 Chúc bạn sử dụng dự án thành công!**

  - Credit Card: 1 giao dịch

  - PayPal: 0*Tài liệu được viết bởi: Trần Minh Hiếu - MSSV 2212368*  

  - MoMo: 0*Cập nhật lần cuối: 24/10/2025*

- **Đây là minh chứng Strategy Pattern hoạt động!**

**5. Xem chi tiết:**
- Scroll xuống → Thấy bảng sản phẩm
- Scroll xuống → Thấy bảng đơn hàng (order vừa tạo)
- Scroll xuống → Thấy lịch sử giao dịch (Strategy: CreditCard)

**6. Export dữ liệu:**
- Click "Export Database"
- File JSON tải xuống
- Mở file → Thấy toàn bộ data

**Ngày hoàn thành:** 24/10/2025


## 🚀 HƯỚNG PHÁT TRIỂN

Nếu muốn mở rộng dự án, có thể:

1. **Thêm Strategy mới:**
   - ZaloPay, ShopeePay, VNPay
   - Chỉ cần tạo class mới implement PaymentStrategy

2. **Backend thực:**
   - Thay localStorage bằng MySQL/MongoDB
   - Tạo REST API với Node.js/Spring Boot

3. **Tính năng mới:**
   - Tìm kiếm sản phẩm
   - Lọc theo giá
   - Đánh giá sản phẩm
   - Lịch sử đơn hàng cho user

4. **Cải thiện UI:**
   - Responsive mobile
   - Dark mode
   - Animation mượt hơn

---
