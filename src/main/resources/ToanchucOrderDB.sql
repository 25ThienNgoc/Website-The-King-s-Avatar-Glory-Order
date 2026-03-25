USE ToanchucOrderDB;
GO

-- Xóa tất cả FOREIGN KEY
DECLARE @sql NVARCHAR(MAX) = ''

SELECT @sql += 'ALTER TABLE [' + OBJECT_NAME(parent_object_id) +
               '] DROP CONSTRAINT [' + name + '];'
FROM sys.foreign_keys

EXEC sp_executesql @sql
GO

-- Sau đó xóa toàn bộ bảng
DECLARE @sql2 NVARCHAR(MAX) = ''

SELECT @sql2 += 'DROP TABLE [' + name + '];'
FROM sys.tables

EXEC sp_executesql @sql2
GO
-- ============================================================

-- 1. Tạo database (nếu chưa có)
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'ToanchucOrderDB')
BEGIN
    CREATE DATABASE ToanchucOrderDB;
END
GO

USE ToanchucOrderDB;
GO

-- 2. Bảng users
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='users' AND xtype='U')
BEGIN
    CREATE TABLE users (
        id       BIGINT IDENTITY(1,1) PRIMARY KEY,
        username VARCHAR(100) NOT NULL UNIQUE,
        password VARCHAR(255) NOT NULL,
        email    VARCHAR(150) NOT NULL UNIQUE,
        phone    VARCHAR(20),
        role     VARCHAR(20)  NOT NULL DEFAULT 'USER',
        enabled  BIT          NOT NULL DEFAULT 1
    );
END
GO

-- 3. Bảng products
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='products' AND xtype='U')
BEGIN
    CREATE TABLE products (
        id          BIGINT IDENTITY(1,1) PRIMARY KEY,
        name        NVARCHAR(255) NOT NULL,
        description NVARCHAR(1000),
        image       NVARCHAR(500) NOT NULL,
        price_old   FLOAT         NOT NULL,
        price_new   FLOAT         NOT NULL,
        category    VARCHAR(50)   NOT NULL,
        rating      VARCHAR(20),
        sold        INT           DEFAULT 0,
        stock       INT           DEFAULT 0,
        ship        NVARCHAR(50)
    );
END
GO

-- 4. Bảng orders
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='orders' AND xtype='U')
BEGIN
    CREATE TABLE orders (
        id           BIGINT IDENTITY(1,1) PRIMARY KEY,
        user_id      BIGINT,
        order_date   DATETIME2    NOT NULL,
        total_amount FLOAT        NOT NULL,
        status       VARCHAR(30)  NOT NULL DEFAULT 'PENDING',
        CONSTRAINT fk_orders_user FOREIGN KEY (user_id) REFERENCES users(id)
    );
END
GO

-- 5. Bảng order_items
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='order_items' AND xtype='U')
BEGIN
    CREATE TABLE order_items (
        id         BIGINT IDENTITY(1,1) PRIMARY KEY,
        order_id   BIGINT NOT NULL,
        product_id BIGINT NOT NULL,
        quantity   INT    NOT NULL,
        price      FLOAT  NOT NULL,
        CONSTRAINT fk_items_order   FOREIGN KEY (order_id)   REFERENCES orders(id),
        CONSTRAINT fk_items_product FOREIGN KEY (product_id) REFERENCES products(id)
    );
END
GO

-- ============================================================
-- Dữ liệu mẫu (chỉ insert nếu bảng trống)
-- LƯU Ý: Users được tạo tự động bởi DataSeeder khi app khởi động
-- với password đã BCrypt encode đúng. KHÔNG insert users ở đây.
-- ============================================================

-- Products
IF NOT EXISTS (SELECT 1 FROM products)
BEGIN
    -- Móc Khóa
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Set Móc Khóa Toàn Chức Cao Thủ', N'Bộ móc khóa acrylic cao cấp, hình ảnh sắc nét.', '/images/Key/Key1.jpg', 100000, 79000, 'mockhoa', '4.8/5', 120, 35, N'30.000đ'),
    (N'Set Móc Khóa Toàn Chức Cao Thủ', N'Bộ móc khóa acrylic cao cấp, hình ảnh sắc nét.', '/images/Key/Key2.jpg', 100000, 79000, 'mockhoa', '4.7/5',  98, 22, N'30.000đ'),
    (N'Set Móc Khóa Toàn Chức Cao Thủ', N'Bộ móc khóa acrylic cao cấp, hình ảnh sắc nét.', '/images/Key/Key3.jpg', 100000, 79000, 'mockhoa', '4.8/5', 150, 10, N'30.000đ'),
    (N'Set Móc Khóa Toàn Chức Cao Thủ', N'Bộ móc khóa acrylic cao cấp, hình ảnh sắc nét.', '/images/Key/Key4.jpg', 100000, 79000, 'mockhoa', '4.9/5', 200,  5, N'30.000đ');

    -- Huy Hiệu
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Set Huy Hiệu Toàn Chức Cao Thủ', N'Set huy hiệu nhân vật, phù hợp sưu tầm và trang trí.', '/images/Badge/Bg1.jpg', 380000, 299999, 'huyhieu', '4.9/5', 210, 12, N'30.000đ'),
    (N'Set Huy Hiệu Toàn Chức Cao Thủ', N'Set huy hiệu nhân vật, phù hợp sưu tầm và trang trí.', '/images/Badge/Bg2.jpg', 380000, 299999, 'huyhieu', '4.8/5', 180, 15, N'30.000đ'),
    (N'Set Huy Hiệu Toàn Chức Cao Thủ', N'Set huy hiệu nhân vật, phù hợp sưu tầm và trang trí.', '/images/Badge/Bg5.jpg', 380000, 299999, 'huyhieu', '4.7/5', 160, 20, N'30.000đ');

    -- Card
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Set Card Toàn Chức Cao Thủ', N'Set card nhân vật, chất liệu giấy cứng, hình ảnh sắc nét.', '/images/Card/Pc1.jpg', 70000, 49000, 'card', '4.5/5', 300, 50, N'20.000đ'),
    (N'Set Card Toàn Chức Cao Thủ', N'Set card nhân vật, chất liệu giấy cứng, hình ảnh sắc nét.', '/images/Card/Pc2.jpg', 70000, 49000, 'card', '4.6/5', 280, 45, N'20.000đ'),
    (N'Set Card Toàn Chức Cao Thủ', N'Set card nhân vật, chất liệu giấy cứng, hình ảnh sắc nét.', '/images/Card/Pc3.jpg', 70000, 49000, 'card', '4.7/5', 250, 40, N'20.000đ'),
    (N'Set Card Toàn Chức Cao Thủ', N'Set card nhân vật, chất liệu giấy cứng, hình ảnh sắc nét.', '/images/Card/Pc4.jpg', 70000, 49000, 'card', '4.5/5', 310, 55, N'20.000đ'),
    (N'Set Card Toàn Chức Cao Thủ', N'Set card nhân vật, chất liệu giấy cứng, hình ảnh sắc nét.', '/images/Card/Pc5.jpg', 70000, 49000, 'card', '4.6/5', 290, 50, N'20.000đ'),
    (N'Set Card Toàn Chức Cao Thủ', N'Set card nhân vật, chất liệu giấy cứng, hình ảnh sắc nét.', '/images/Card/Pc6.jpg', 70000, 49000, 'card', '4.7/5', 260, 35, N'20.000đ'),
    (N'Set Card Toàn Chức Cao Thủ', N'Set card nhân vật, chất liệu giấy cứng, hình ảnh sắc nét.', '/images/Card/Pc7.jpg', 70000, 49000, 'card', '4.5/5', 320, 60, N'20.000đ'),
    (N'Set Card Toàn Chức Cao Thủ', N'Set card nhân vật, chất liệu giấy cứng, hình ảnh sắc nét.', '/images/Card/Pc8.jpg', 70000, 49000, 'card', '4.6/5', 300, 55, N'20.000đ');

    -- Pola
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Ảnh Pola Toàn Chức Cao Thủ', N'Ảnh Pola chất liệu giấy ảnh cao cấp.', '/images/Pola/Pola1.jpg', 50000, 35000, 'pola', '4.5/5', 150, 25, N'10.000đ'),
    (N'Ảnh Pola Toàn Chức Cao Thủ', N'Ảnh Pola chất liệu giấy ảnh cao cấp.', '/images/Pola/Pola2.jpg', 50000, 35000, 'pola', '4.6/5', 130, 20, N'10.000đ'),
    (N'Ảnh Pola Toàn Chức Cao Thủ', N'Ảnh Pola chất liệu giấy ảnh cao cấp.', '/images/Pola/Pola3.jpg', 50000, 35000, 'pola', '4.7/5', 120, 15, N'10.000đ');

    -- Bàn Phím
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Bàn Phím Cơ Toàn Chức Cao Thủ', N'Bàn phím cơ chủ đề Toàn Chức Cao Thủ, switch chất lượng cao.', '/images/BanPhim/Kw1.jpg', 1200000, 999000, 'banphim', '4.8/5', 75, 10, N'50.000đ'),
    (N'Bàn Phím Cơ Toàn Chức Cao Thủ', N'Bàn phím cơ chủ đề Toàn Chức Cao Thủ, switch chất lượng cao.', '/images/BanPhim/Kw2.jpg', 1200000, 999000, 'banphim', '4.9/5', 85,  8, N'50.000đ');

    -- Figure
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Set Figure Toàn Chức Cao Thủ', N'Figure nhân vật, chi tiết sắc nét, chất liệu nhựa cao cấp.', '/images/Fig/Fig1.jpg', 2000000, 1599000, 'figure', '4.9/5', 60, 5, N'70.000đ'),
    (N'Set Figure Toàn Chức Cao Thủ', N'Figure nhân vật, chi tiết sắc nét, chất liệu nhựa cao cấp.', '/images/Fig/Fig2.jpg', 2000000, 1599000, 'figure', '4.8/5', 55, 4, N'70.000đ');

    -- Shikishi
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Set Shikishi Toàn Chức Cao Thủ', N'Shikishi tranh vẽ tay trên giấy truyền thống.', '/images/Sks/Sks1.jpg', 150000, 129000, 'shikishi', '4.7/5', 110, 20, N'15.000đ'),
    (N'Set Shikishi Toàn Chức Cao Thủ', N'Shikishi tranh vẽ tay trên giấy truyền thống.', '/images/Sks/Sks2.jpg', 150000, 129000, 'shikishi', '4.8/5', 120, 18, N'15.000đ'),
    (N'Set Shikishi Toàn Chức Cao Thủ', N'Shikishi tranh vẽ tay trên giấy truyền thống.', '/images/Sks/Sks3.jpg', 150000, 129000, 'shikishi', '4.6/5', 100, 25, N'15.000đ'),
    (N'Set Shikishi Toàn Chức Cao Thủ', N'Shikishi tranh vẽ tay trên giấy truyền thống.', '/images/Sks/Sks4.jpg', 150000, 129000, 'shikishi', '4.7/5', 115, 22, N'15.000đ'),
    (N'Set Shikishi Toàn Chức Cao Thủ', N'Shikishi tranh vẽ tay trên giấy truyền thống.', '/images/Sks/Sks5.jpg', 150000, 129000, 'shikishi', '4.8/5', 130, 16, N'15.000đ');

    -- Vé
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Set Vé Toàn Chức Cao Thủ', N'Vé sự kiện Toàn Chức Cao Thủ, số lượng giới hạn.', '/images/Ve/Ve1.jpg', 150000, 99000, 've', '4.8/5',  90, 10, N'10.000đ'),
    (N'Set Vé Toàn Chức Cao Thủ', N'Vé sự kiện Toàn Chức Cao Thủ, số lượng giới hạn.', '/images/Ve/Ve2.jpg', 150000, 99000, 've', '4.9/5', 110,  8, N'10.000đ');

    -- Standee
    INSERT INTO products (name, description, image, price_old, price_new, category, rating, sold, stock, ship) VALUES
    (N'Set Standee Toàn Chức Cao Thủ', N'Standee acrylic nhân vật, in sắc nét, đứng vững.', '/images/Std/Std1.jpg', 380000, 299000, 'standee', '4.8/5',  95, 18, N'30.000đ'),
    (N'Set Standee Toàn Chức Cao Thủ', N'Standee acrylic nhân vật, in sắc nét, đứng vững.', '/images/Std/Std2.jpg', 380000, 299000, 'standee', '4.7/5',  88, 14, N'30.000đ'),
    (N'Set Standee Toàn Chức Cao Thủ', N'Standee acrylic nhân vật, in sắc nét, đứng vững.', '/images/Std/Std3.jpg', 380000, 299000, 'standee', '4.9/5', 102, 20, N'30.000đ'),
    (N'Set Standee Toàn Chức Cao Thủ', N'Standee acrylic nhân vật, in sắc nét, đứng vững.', '/images/Std/Std4.jpg', 380000, 299000, 'standee', '4.6/5',  76, 12, N'30.000đ');
END
GO
