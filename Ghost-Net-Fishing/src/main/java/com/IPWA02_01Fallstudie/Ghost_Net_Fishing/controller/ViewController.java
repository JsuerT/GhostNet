package com.IPWA02_01Fallstudie.Ghost_Net_Fishing.controller;

import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNet;
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNetStatus; // Wichtig!
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.service.GhostNetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*; // Importiert GetMapping, PostMapping, ModelAttribute, RequestParam

@Controller
public class ViewController {

    private final GhostNetService service;

    @Autowired
    public ViewController(GhostNetService service) {
        this.service = service;
    }
@GetMapping("/")
public String showIndex(@RequestParam(name = "role", defaultValue = "melder") String role, Model model) {
    model.addAttribute("nets", service.getAllGhostNets());
    model.addAttribute("role", role); // Wir geben die gewählte Rolle an das HTML weiter
    return "index";
}
    @GetMapping("/new-net")
    public String showReportForm(Model model) {
        model.addAttribute("newNet", new GhostNet());
        return "report-net"; 
    }

    @PostMapping("/save-net")
    public String saveNet(@ModelAttribute("newNet") GhostNet net, @RequestParam String reporterName) {
        net.setReporterName(reporterName);
        net.setStatus(GhostNetStatus.GEMELDET);
        service.saveGhostNet(net);
        return "redirect:/";
    }
    
// 1. Die Seite mit den Details laden
    @GetMapping("/edit-net/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
         GhostNet net = service.getAllGhostNets().stream()
            .filter(n -> n.getId().equals(id))
            .findFirst()
            .orElse(null);
    
         if (net == null) return "redirect:/";
    
        model.addAttribute("net", net);
        return "edit-net";
    }

    @PostMapping("/update-net-status")
    public String updateNetStatus(
        @RequestParam Long id, 
        @RequestParam GhostNetStatus status,
        @RequestParam String recoveryName,

        @RequestParam String recoveryPhone) {
    
            service.updateStatus(id, status, recoveryName, recoveryPhone);
             return "redirect:/";
         }

    @GetMapping("/delete-net/{id}")
public String deleteNet(@PathVariable Long id) {
    service.deleteGhostNet(id);
    return "redirect:/";
}

}
