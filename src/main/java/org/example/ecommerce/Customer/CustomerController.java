package org.example.ecommerce.Customer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomerController {
    @RequestMapping("/home")
    public String home() {
        return "home.html";
    }
}
