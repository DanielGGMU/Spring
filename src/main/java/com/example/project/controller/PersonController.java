package com.example.project.controller;

import com.example.project.model.Person;
import com.example.project.service.PersonService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/people")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    // Krok 3: Lista wszystkich osób
    @GetMapping
    public String getPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    // Krok 3: Pojedyncza osoba po indeksie
    @GetMapping("/{id}")
    public String getPerson(@PathVariable int id, Model model) {
        model.addAttribute("person", personService.getPerson(id));
        return "person";
    }

    // Krok 4: Formularz dodawania nowej osoby (GET)
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "add-person";
    }

    // Krok 4: Obsługa danych z formularza (POST)
    @PostMapping("/add")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}