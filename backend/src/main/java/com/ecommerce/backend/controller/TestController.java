package com.ecommerce.backend.controller;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/v1/test")
public class TestController {
    @GetMapping("/customer")
    @PreAuthorize("hasRole('CUSTOMER')")
    public String customerEndpoint(){
        return "CUSTOMER access granted";
    }
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminEndPoint(){
        return "ADMIN access granted";
    }
    @GetMapping("/seller")
    @PreAuthorize("hasRole('SELLER')")
    public String  sellerEndPoint(){
        return "SELLER access granted";
    }
}
