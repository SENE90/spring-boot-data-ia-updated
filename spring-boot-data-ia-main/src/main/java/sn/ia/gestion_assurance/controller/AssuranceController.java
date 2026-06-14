package sn.ia.gestion_assurance.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sn.ia.gestion_assurance.entity.Assurance;
import sn.ia.gestion_assurance.repository.AssuranceRepository;

@Controller
@RequestMapping("/assurance")
public class AssuranceController {

    private AssuranceRepository assuranceRepository;

    public AssuranceController(AssuranceRepository assuranceRepository) {
        this.assuranceRepository = assuranceRepository;
    }

    @GetMapping
    public String getAllAssurance(Model model) {
        model.addAttribute("assurances", assuranceRepository.findAll());
        return "assurance/index";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("assuranceForm", new Assurance());
        return "assurance/add";
    }

    @PostMapping
    public String save(@ModelAttribute Assurance formAssurance) {
        assuranceRepository.save(formAssurance);
        return "redirect:/assurance";
    }
}
