package com.example.daon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.daon.service.ProductService;
import com.example.daon.vo.ProductVo;

@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/list")
    public String productList(Model model) {

        List<ProductVo> list = productService.getProductList();
        System.out.println("📌 상품 개수 = " + list.size());
        model.addAttribute("list", list);

        return "product/list"; // JSP 경로
    }
}
