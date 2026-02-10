package com.Cicosy.Inventory.Management.Controller;
import org.springframework.web.bind.annotation.BindParam;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
@RequestMapping("/")
    public String Index(){
    return "index.html";

    }
}
