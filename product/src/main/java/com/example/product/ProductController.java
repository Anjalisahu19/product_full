package com.example.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ModelAttribute;
// import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductController {
    @Autowired
    private ProductService ps;

    @GetMapping("/")
    public String Homepage() {
        return "home";
    }

    @GetMapping("/shop")
    public String Productpage() {
        return "shop";
    }

    @GetMapping("/add")
    public String showAddProductForm() {
        return "add-product";
    }

    // @PostMapping("/add")
    // public String saveProduct(@ModelAttribute Product product){
    //     ps.saveProduct(product);
    //     return "redirect:/shop";
    // }
}
