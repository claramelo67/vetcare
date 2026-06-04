package com.vetcare;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final PacienteRepository pacienteRepository;
    private final ResponsavelRepository responsavelRepository;
    private final AgendamentoRepository agendamentoRepository;

    public HomeController(PacienteRepository pacienteRepository,
                          ResponsavelRepository responsavelRepository,
                          AgendamentoRepository agendamentoRepository) {
        this.pacienteRepository = pacienteRepository;
        this.responsavelRepository = responsavelRepository;
        this.agendamentoRepository = agendamentoRepository;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalPacientes", pacienteRepository.count());
        model.addAttribute("totalResponsaveis", responsavelRepository.count());
        model.addAttribute("totalAgendamentos", agendamentoRepository.count());

        return "dashboard";
    }
}