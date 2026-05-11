package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/exam01")
public class Exam01Controller {

    @RequestMapping("/form")
    public String nameform() {
        return "exam01/nameform";
    }

    @RequestMapping("/result")
    public String resultName(String name, Model model) {
        model.addAttribute("name", name);
        return "exam01/result";
    }

}
