package es.curso.oliver.controller;

import es.curso.oliver.domain.Obra;
import es.curso.oliver.repository.ObraRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/obras")
public class ObraController {

    private final ObraRepository obraRepository;

    public ObraController(ObraRepository obraRepository) {
        this.obraRepository = obraRepository;
    }

    // Listar
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("obras", obraRepository.buscarTodos());
        return "obras/lista";
    }

    // Formulario nueva obra
    @GetMapping("/nueva")
    public String nuevaForm(Model model) {
        model.addAttribute("obra", new Obra());
        return "obras/formulario";
    }

    // Guardar nueva obra
    @PostMapping("/nueva")
    public String guardar(Obra obra) {
        obraRepository.guardar(obra);
        return "redirect:/obras";
    }

    // Formulario editar obra
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        obraRepository.buscarPorId(id).ifPresent(o -> model.addAttribute("obra", o));
        return "obras/formulario";
    }

    // Actualizar obra
    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable Long id, Obra obra) {
        obra.setId(id);
        obraRepository.actualizar(obra);
        return "redirect:/obras";
    }

    // Eliminar obra
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        obraRepository.eliminarPorId(id);
        return "redirect:/obras";
    }
}
