package repository.imp;

import model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class ProductRepository {
    public List<Product> getProducts() {
        return List.of(
                new Product(1, "Laptop Lenovo IdeaPad 3", 14900000, "Laptop văn phòng mạnh mẽ", "laptop1.jpg"),
                new Product(2, "iPhone 14 Pro Max", 29900000, "Điện thoại cao cấp của Apple", "iphone14.jpg"),
                new Product(3, "Samsung Galaxy S23", 25900000, "Flagship mạnh mẽ từ Samsung", "samsung_s23.jpg"),
                new Product(4, "Tai nghe Sony WH-1000XM4", 5990000, "Tai nghe chống ồn chủ động", "sony_headphones.jpg"),
                new Product(5, "Chuột Logitech MX Master 3", 2290000, "Chuột không dây cao cấp", "logitech_mx3.jpg"),
                new Product(6, "Màn hình LG UltraWide 34", 8990000, "Màn hình cong cho dân thiết kế", "lg_ultrawide.jpg"),
                new Product(7, "Bàn phím cơ Keychron K6", 2190000, "Bàn phím nhỏ gọn, hỗ trợ bluetooth", "keychron_k6.jpg"),
                new Product(8, "Apple MacBook Air M2", 27900000, "Laptop siêu nhẹ với chip M2", "macbook_air_m2.jpg"),
                new Product(9, "Ổ cứng SSD Samsung 970 EVO 1TB", 2490000, "SSD tốc độ cao cho máy tính", "ssd_970evo.jpg"),
                new Product(10, "Ghế công thái học Sihoo M57", 4890000, "Ghế văn phòng hỗ trợ cột sống", "sihoo_m57.jpg")
        );

    }
}
