package com.java.aulaweb04;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class PageController {

    @GetMapping("/formulario")
    public String formulario() {
        return "formulario";
    }

    @PostMapping("/resultado")
    public String resultado(@RequestParam String nome,
            @RequestParam double preco,
            @RequestParam int quantidade,
            Model model) {
        model.addAttribute("nome", nome);
        model.addAttribute("preco", preco);
        model.addAttribute("quantidade", quantidade);

        double valortotal = preco * quantidade;

        model.addAttribute("valortotal", valortotal);

        return "resultado";
    }

}
