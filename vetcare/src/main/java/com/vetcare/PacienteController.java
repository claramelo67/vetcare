
package com.vetcare;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PacienteController {

    private final PacienteRepository pacienteRepository;

    public PacienteController(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    @GetMapping("/pacientes")
    public String listarPacientes(Model model) {
        model.addAttribute("pacientes", pacienteRepository.findAll());
        return "pacientes";
    }

    @GetMapping("/pacientes/novo")
    public String novoPaciente(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "form-paciente";
    }

    @PostMapping("/pacientes/salvar")
    public String salvarPaciente(@ModelAttribute Paciente paciente) {
        pacienteRepository.save(paciente);
        return "redirect:/pacientes";
    }

    @GetMapping("/pacientes/excluir/{id}")
    public String excluirPaciente(@PathVariable Long id) {
        pacienteRepository.deleteById(id);
        return "redirect:/pacientes";
    }
    @GetMapping("/pacientes/editar/{id}")
public String editarPaciente(@PathVariable Long id, Model model) {

    Paciente paciente =
            pacienteRepository.findById(id).orElseThrow();

    model.addAttribute("paciente", paciente);

    return "form-paciente";
}
}