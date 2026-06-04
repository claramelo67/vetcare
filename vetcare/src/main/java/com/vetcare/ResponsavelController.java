package com.vetcare;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ResponsavelController {

    private final ResponsavelRepository responsavelRepository;

    public ResponsavelController(ResponsavelRepository responsavelRepository) {
        this.responsavelRepository = responsavelRepository;
    }

    @GetMapping("/responsaveis")
    public String listarResponsaveis(Model model) {
        model.addAttribute("responsaveis", responsavelRepository.findAll());
        return "responsaveis";
    }

    @GetMapping("/responsaveis/novo")
    public String novoResponsavel(Model model) {
        model.addAttribute("responsavel", new Responsavel());
        return "form-responsavel";
    }

    @PostMapping("/responsaveis/salvar")
    public String salvarResponsavel(@ModelAttribute Responsavel responsavel) {
        responsavelRepository.save(responsavel);
        return "redirect:/responsaveis";
    }

    @GetMapping("/responsaveis/editar/{id}")
    public String editarResponsavel(@PathVariable Long id, Model model) {
        Responsavel responsavel = responsavelRepository.findById(id).orElseThrow();
        model.addAttribute("responsavel", responsavel);
        return "form-responsavel";
    }

    @GetMapping("/responsaveis/excluir/{id}")
    public String excluirResponsavel(@PathVariable Long id) {
        responsavelRepository.deleteById(id);
        return "redirect:/responsaveis";
    }
}