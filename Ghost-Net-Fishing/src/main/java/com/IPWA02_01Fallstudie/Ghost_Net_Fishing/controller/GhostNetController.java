package com.IPWA02_01Fallstudie.Ghost_Net_Fishing.controller;
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNetStatus;
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNet;
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.service.GhostNetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ghostnets") 

    public class GhostNetController {

    private final GhostNetService service;

    @Autowired
    public GhostNetController(GhostNetService service) {
        this.service = service;
    }

    @GetMapping
    public List<GhostNet> getAll() {
        return service.getAllGhostNets();
    }

    @PostMapping
    public GhostNet create(@RequestBody GhostNet net) {
        return service.saveGhostNet(net);
    }

    @PutMapping("/{id}/status")
    public GhostNet updateStatus(
        @PathVariable Long id,
        @RequestParam GhostNetStatus status,
        @RequestParam String name,
        @RequestParam(required = false) String phone) {
    
    return service.updateStatus(id, status, name, phone);
}
}
