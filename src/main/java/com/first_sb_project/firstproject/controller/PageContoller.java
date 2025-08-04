package com.first_sb_project.firstproject.controller;

import com.first_sb_project.firstproject.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageContoller {

    ProductService productService;


    @Autowired
    public PageContoller(ProductService productService) {
        this.productService = productService;
    }

    @RequestMapping("/")
    public String loginPage() {
        System.out.println("goin to index page");
        return "index";
    }

    @RequestMapping("/dashbord")
    public String showDashbord() {
        System.out.println("goin to index page");
        if (productService.viewProducts())
            return "dashbord";
        else
            return "index";
    }

}
