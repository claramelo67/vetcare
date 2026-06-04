package com.vetcare;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class AgendamentoController {

    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoController(AgendamentoRepository agendamentoRepository) {
        this.agendamentoRepository = agendamentoRepository;
    }

    @GetMapping("/agendamentos")
    public String listarAgendamentos(Model model) {
        model.addAttribute("agendamentos", agendamentoRepository.findAll());
        return "agendamentos";
    }

    @GetMapping("/agendamentos/novo")
    public String novoAgendamento(Model model) {
        model.addAttribute("agendamento", new Agendamento());
        return "form-agendamento";
    }

    @PostMapping("/agendamentos/salvar")
    public String salvarAgendamento(@ModelAttribute Agendamento agendamento) {
        agendamentoRepository.save(agendamento);
        return "redirect:/agendamentos";
    }

    @GetMapping("/agendamentos/editar/{id}")
    public String editarAgendamento(@PathVariable Long id, Model model) {
        Agendamento agendamento = agendamentoRepository.findById(id).orElseThrow();
        model.addAttribute("agendamento", agendamento);
        return "form-agendamento";
    }

    @GetMapping("/agendamentos/excluir/{id}")
    public String excluirAgendamento(@PathVariable Long id) {
        agendamentoRepository.deleteById(id);
        return "redirect:/agendamentos";
    }
}