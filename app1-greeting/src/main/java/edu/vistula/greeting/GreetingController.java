package edu.vistula.greeting;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class GreetingController {
    @GetMapping("/hello")
    @ResponseBody
    public String hello() {
        return "Hello from my first Spring application!";
    }

    @GetMapping("/greeting")
    public String greeting(Model model) {
        model.addAttribute("name", "Vistula University");
        return "greeting";
    }
}
