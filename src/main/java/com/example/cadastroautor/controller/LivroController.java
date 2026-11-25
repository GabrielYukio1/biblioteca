
package com.example.cadastroautor.controller;

import com.example.cadastroautor.model.Livro;
import com.example.cadastroautor.repository.LivroRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LivroController {

    private final LivroRepository repository;

    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/livros")
    public String listarLivros(Model model) {
        model.addAttribute("livros", repository.findAll());
        return "livros/lista";
    }

    @GetMapping("/livros/novo")
    public String novoLivro(Model model) {
        model.addAttribute("livro", new Livro());
        return "livros/form";
    }

    @PostMapping("/livros")
    public String salvarLivro(@ModelAttribute Livro livro) {
        repository.save(livro);
        return "redirect:/livros";
    }

    @GetMapping("/livros/editar/{id}")
    public String editarLivro(@PathVariable Long id, Model model) {
        Livro livro = repository.findById(id).orElseThrow();
        model.addAttribute("livro", livro);
        return "livros/form";
    }

    @GetMapping("/livros/excluir/{id}")
    public String excluirLivro(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/livros";
    }
}
