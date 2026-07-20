package org.example.controller;

import org.example.entity.Person;
import org.example.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private PersonService service;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("person", new Person());

        return "index";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Person person, Model model) {

        service.savePerson(person);

        model.addAttribute("message", "Record Saved Successfully!");
        model.addAttribute("person", new Person());

        return "index";
    }

}