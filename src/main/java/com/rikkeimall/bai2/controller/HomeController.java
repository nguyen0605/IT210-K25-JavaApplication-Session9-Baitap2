package com.rikkeimall.bai2.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String homePage(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model) {

        if ("Khách lạ".equals(guestName)) {
            model.addAttribute("msg", "Chào khách lạ");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }

        return "home";
    }

    @PostMapping("/save-name")
    public String saveName(@RequestParam("guestName") String guestName,
                           HttpServletResponse response) {
        Cookie cookie = new Cookie("guest_name", guestName);
        cookie.setPath("/");
        cookie.setMaxAge(30 * 24 * 60 * 60);
        response.addCookie(cookie);

        return "redirect:/home";
    }
}
