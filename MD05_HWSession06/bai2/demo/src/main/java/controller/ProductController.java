package controller;

import model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductService productService;
    @GetMapping
    public String findAll(Model model) {
        model.addAttribute("products",productService.findAll());
        return "product";
    }
    @PostMapping
    public String addProduct(@RequestParam("id") int id,
                             @RequestParam("name") String name,
                             @RequestParam("price") double price,
                             @RequestParam("desc") String desc,
                             @RequestParam("image") String image,
                             Model model) {
        Product product = new Product(id, name, price, desc, image);
        model.addAttribute("product",product);
        return "success";
    }
    @GetMapping("/add")
    public String addProduct(Model model) {
        return "addProduct";
    }

}
