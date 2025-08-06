package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/register")
public class RegisterController {
    @GetMapping
    public String registerForm(Model model) {
        return "register";
    }
    @PostMapping
    public String register(@RequestParam("username") String username,
                           @RequestParam("email") String email,
                           @RequestParam("phone") String phone,
                           Model model) {
        if(username == null || username.isEmpty() || email == null || email.isEmpty()){
            model.addAttribute("error","username or email empty");
            return "register";
        }
        return "success";
    }

}

