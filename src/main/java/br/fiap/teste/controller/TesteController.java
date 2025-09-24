package br.fiap.teste.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TesteController {
    @PostMapping("/saudar")
    public String saudar (@RequestParam String nome, Model model){
        model.addAttribute("nome", nome);
        return "index";

    }
}
