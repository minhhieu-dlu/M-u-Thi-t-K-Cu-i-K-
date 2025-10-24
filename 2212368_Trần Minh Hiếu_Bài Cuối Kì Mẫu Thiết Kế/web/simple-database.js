/**
 * DATABASE ĐơN GIẢN - Sử dụng localStorage (Lưu trong trình duyệt)
 * Chỉ cần mở HTML trong trình duyệt!
 */

class SimpleDatabase {
    constructor() {
        this.DB_NAME = 'hieutech_store';
        this.initDatabase();
    }

    // Khởi tạo database lần đầu
    initDatabase() {
        if (!localStorage.getItem(this.DB_NAME)) {
            const initialData = {
                products: this.getInitialProducts(),
                orders: [],
                transactions: [],
                settings: {
                    initialized: true,
                    createdAt: new Date().toISOString()
                }
            };
            this.saveDatabase(initialData);
            console.log('✅ Database đã được khởi tạo với 13 sản phẩm mẫu');
        }
    }

    // Lấy toàn bộ database
    getDatabase() {
        const data = localStorage.getItem(this.DB_NAME);
        return data ? JSON.parse(data) : null;
    }

    // Lưu toàn bộ database
    saveDatabase(data) {
        localStorage.setItem(this.DB_NAME, JSON.stringify(data));
    }

    // ==================== PRODUCTS ====================

    // Lấy tất cả sản phẩm
    getAllProducts() {
        const db = this.getDatabase();
        return db.products.filter(p => p.active);
    }

    // Lấy sản phẩm theo ID
    getProductById(id) {
        const db = this.getDatabase();
        return db.products.find(p => p.id === id);
    }

    // Lấy sản phẩm theo category
    getProductsByCategory(category) {
        const db = this.getDatabase();
        return db.products.filter(p => p.category === category && p.active);
    }

    // Thêm sản phẩm mới
    addProduct(product) {
        const db = this.getDatabase();
        const newProduct = {
            id: Date.now(), // ID tự động
            ...product,
            active: true,
            createdAt: new Date().toISOString()
        };
        db.products.push(newProduct);
        this.saveDatabase(db);
        return newProduct;
    }

    // Cập nhật sản phẩm
    updateProduct(id, updates) {
        const db = this.getDatabase();
        const index = db.products.findIndex(p => p.id === id);
        if (index !== -1) {
            db.products[index] = { ...db.products[index], ...updates };
            this.saveDatabase(db);
            return db.products[index];
        }
        return null;
    }

    // Giảm số lượng tồn kho
    decreaseStock(productId, quantity) {
        const db = this.getDatabase();
        const product = db.products.find(p => p.id === productId);
        if (product && product.stock >= quantity) {
            product.stock -= quantity;
            this.saveDatabase(db);
            return true;
        }
        return false;
    }

    // ==================== ORDERS ====================

    // Tạo đơn hàng mới
    createOrder(orderData) {
        const db = this.getDatabase();
        const newOrder = {
            id: Date.now(),
            orderNumber: 'ORD' + Date.now(),
            customerName: orderData.customerName || 'Khách hàng',
            customerEmail: orderData.customerEmail || '',
            items: orderData.items, // [{productId, quantity, price}]
            totalAmount: orderData.totalAmount,
            status: 'PENDING',
            createdAt: new Date().toISOString()
        };
        db.orders.push(newOrder);
        this.saveDatabase(db);
        return newOrder;
    }

    // Lấy đơn hàng theo ID
    getOrderById(id) {
        const db = this.getDatabase();
        return db.orders.find(o => o.id === id);
    }

    // Lấy tất cả đơn hàng
    getAllOrders() {
        const db = this.getDatabase();
        return db.orders.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt));
    }

    // Cập nhật trạng thái đơn hàng
    updateOrderStatus(orderId, status) {
        const db = this.getDatabase();
        const order = db.orders.find(o => o.id === orderId);
        if (order) {
            order.status = status;
            order.updatedAt = new Date().toISOString();
            this.saveDatabase(db);
            return order;
        }
        return null;
    }

    // ==================== TRANSACTIONS ====================

    // Lưu giao dịch thanh toán (Strategy Pattern)
    saveTransaction(transactionData) {
        const db = this.getDatabase();
        const newTransaction = {
            id: Date.now(),
            orderId: transactionData.orderId,
            orderNumber: transactionData.orderNumber,
            amount: transactionData.amount,
            paymentStrategy: transactionData.paymentStrategy, // 'CreditCard', 'PayPal', 'MoMo'
            status: transactionData.status, // 'SUCCESS' or 'FAILED'
            customerName: transactionData.customerName || '',
            createdAt: new Date().toISOString()
        };
        db.transactions.push(newTransaction);
        this.saveDatabase(db);
        return newTransaction;
    }

    // Lấy tất cả giao dịch
    getAllTransactions() {
        const db = this.getDatabase();
        return db.transactions.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt));
    }

    // Lấy giao dịch theo strategy
    getTransactionsByStrategy(strategy) {
        const db = this.getDatabase();
        return db.transactions.filter(t => t.paymentStrategy === strategy);
    }

    // ==================== ANALYTICS ====================

    // Thống kê Strategy nào được dùng nhiều nhất
    getStrategyStatistics() {
        const db = this.getDatabase();
        const stats = {};
        
        db.transactions.forEach(tx => {
            const strategy = tx.paymentStrategy;
            if (!stats[strategy]) {
                stats[strategy] = {
                    strategy: strategy,
                    totalUses: 0,
                    successCount: 0,
                    failedCount: 0,
                    totalRevenue: 0
                };
            }
            stats[strategy].totalUses++;
            if (tx.status === 'SUCCESS') {
                stats[strategy].successCount++;
                stats[strategy].totalRevenue += tx.amount;
            } else {
                stats[strategy].failedCount++;
            }
        });

        return Object.values(stats).sort((a, b) => b.totalUses - a.totalUses);
    }

    // Sản phẩm bán chạy nhất
    getBestSellingProducts() {
        const db = this.getDatabase();
        const productSales = {};

        db.orders.forEach(order => {
            order.items.forEach(item => {
                if (!productSales[item.productId]) {
                    productSales[item.productId] = {
                        productId: item.productId,
                        totalQuantity: 0,
                        totalRevenue: 0
                    };
                }
                productSales[item.productId].totalQuantity += item.quantity;
                productSales[item.productId].totalRevenue += item.price * item.quantity;
            });
        });

        return Object.values(productSales)
            .sort((a, b) => b.totalQuantity - a.totalQuantity)
            .slice(0, 10);
    }

    // Tổng doanh thu
    getTotalRevenue() {
        const db = this.getDatabase();
        return db.transactions
            .filter(t => t.status === 'SUCCESS')
            .reduce((sum, t) => sum + t.amount, 0);
    }

    // ==================== UTILITIES ====================

    // Xóa toàn bộ database
    clearDatabase() {
        localStorage.removeItem(this.DB_NAME);
        console.log('🗑️ Database đã được xóa');
    }

    // Reset database về trạng thái ban đầu
    resetDatabase() {
        this.clearDatabase();
        this.initDatabase();
        console.log('🔄 Database đã được reset về trạng thái ban đầu');
    }

    // Export database ra JSON file
    exportDatabase() {
        const db = this.getDatabase();
        const dataStr = JSON.stringify(db, null, 2);
        const dataBlob = new Blob([dataStr], { type: 'application/json' });
        const url = URL.createObjectURL(dataBlob);
        const link = document.createElement('a');
        link.href = url;
        link.download = `hieutech_backup_${new Date().toISOString()}.json`;
        link.click();
        console.log('📥 Database đã được export');
    }

    // Import database từ JSON
    importDatabase(jsonData) {
        try {
            const data = typeof jsonData === 'string' ? JSON.parse(jsonData) : jsonData;
            this.saveDatabase(data);
            console.log('📤 Database đã được import thành công');
            return true;
        } catch (error) {
            console.error('❌ Lỗi import database:', error);
            return false;
        }
    }

    // ==================== INITIAL DATA ====================

    getInitialProducts() {
        return [
            {
                id: 1,
                name: "Laptop Gaming ROG Strix G15",
                description: "AMD Ryzen 9, RTX 4060, 16GB RAM, 512GB SSD",
                price: 35000000,
                stock: 10,
                category: "Laptop",
                image: "https://via.placeholder.com/300x200?text=ROG+Strix+G15",
                active: true
            },
            {
                id: 2,
                name: 'MacBook Pro 14" M3',
                description: "Apple M3 chip, 16GB RAM, 512GB SSD",
                price: 45000000,
                stock: 5,
                category: "Laptop",
                image: "https://via.placeholder.com/300x200?text=MacBook+Pro+M3",
                active: true
            },
            {
                id: 3,
                name: "Dell XPS 13 Plus",
                description: "Intel Core i7-13700H, 16GB RAM, 512GB SSD",
                price: 32000000,
                stock: 8,
                category: "Laptop",
                image: "https://via.placeholder.com/300x200?text=Dell+XPS+13",
                active: true
            },
            {
                id: 4,
                name: 'LG UltraGear 27" Gaming Monitor',
                description: "2560x1440, 144Hz, IPS, G-Sync Compatible",
                price: 8500000,
                stock: 15,
                category: "Monitor",
                image: "https://via.placeholder.com/300x200?text=LG+UltraGear",
                active: true
            },
            {
                id: 5,
                name: 'Samsung Odyssey G7 32"',
                description: "3840x2160, 240Hz, Curved, HDR600",
                price: 15000000,
                stock: 7,
                category: "Monitor",
                image: "https://via.placeholder.com/300x200?text=Samsung+G7",
                active: true
            },
            {
                id: 6,
                name: "Logitech MX Master 3S",
                description: "Wireless Mouse, 8000 DPI, Multi-Device",
                price: 2500000,
                stock: 30,
                category: "Accessories",
                image: "https://via.placeholder.com/300x200?text=MX+Master+3S",
                active: true
            },
            {
                id: 7,
                name: "Razer DeathAdder V3 Pro",
                description: "Gaming Mouse, 30000 DPI, Wireless",
                price: 3500000,
                stock: 20,
                category: "Accessories",
                image: "https://via.placeholder.com/300x200?text=DeathAdder+V3",
                active: true
            },
            {
                id: 8,
                name: "Keychron K8 Pro",
                description: "Mechanical Keyboard, Hot-swappable, RGB",
                price: 3200000,
                stock: 12,
                category: "Keyboard",
                image: "https://via.placeholder.com/300x200?text=Keychron+K8",
                active: true
            },
            {
                id: 9,
                name: "Corsair K70 RGB Pro",
                description: "Mechanical Gaming Keyboard, Cherry MX",
                price: 3500000,
                stock: 10,
                category: "Keyboard",
                image: "https://via.placeholder.com/300x200?text=Corsair+K70",
                active: true
            },
            {
                id: 10,
                name: "Sony WH-1000XM5",
                description: "Wireless Noise Cancelling Headphones",
                price: 8500000,
                stock: 15,
                category: "Accessories",
                image: "https://via.placeholder.com/300x200?text=Sony+XM5",
                active: true
            },
            {
                id: 11,
                name: "Samsung 990 PRO 2TB",
                description: "NVMe SSD, PCIe 4.0, 7450MB/s Read",
                price: 6500000,
                stock: 25,
                category: "Storage",
                image: "https://via.placeholder.com/300x200?text=Samsung+990+PRO",
                active: true
            },
            {
                id: 12,
                name: "WD Black SN850X 1TB",
                description: "NVMe SSD, PCIe 4.0, Gaming Optimized",
                price: 3500000,
                stock: 20,
                category: "Storage",
                image: "https://via.placeholder.com/300x200?text=WD+Black",
                active: true
            },
            {
                id: 13,
                name: "Blue Yeti USB Microphone",
                description: "Professional USB Mic, Multi-Pattern",
                price: 3200000,
                stock: 18,
                category: "Accessories",
                image: "https://via.placeholder.com/300x200?text=Blue+Yeti",
                active: true
            }
        ];
    }
}

// Tạo instance database global
const db = new SimpleDatabase();

// Expose ra window để dùng ở mọi nơi
window.HieuTechDB = db;

console.log('✅ Simple Database đã sẵn sàng!');
console.log('📊 Sử dụng: window.HieuTechDB hoặc db');
