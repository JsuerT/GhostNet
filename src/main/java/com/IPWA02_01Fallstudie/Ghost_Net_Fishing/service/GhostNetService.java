package com.IPWA02_01Fallstudie.Ghost_Net_Fishing.service;

import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNetStatus;
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNet;
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.repository.GhostNetRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GhostNetService {

    private final GhostNetRepository repository;

    public GhostNetService(GhostNetRepository repository) {
        this.repository = repository;
    }

    public List<GhostNet> getAllGhostNets() {
        return repository.findAll();
    }

    public GhostNet saveGhostNet(GhostNet net) {
        //koordinaten validierung 
        if (net.getLatitude() < -90 || net.getLatitude() > 90) {
            throw new IllegalArgumentException("Die Koordinaten sind ungültig.");
        }
        if (net.getLongitude() < -180 || net.getLongitude() > 180) {
            throw new IllegalArgumentException("Die Koordinaten sind ungültig.");
        }
        return repository.save(net);
    }



    public GhostNet updateStatus(Long id, GhostNetStatus newStatus, String name, String phone) {
        GhostNet net = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Netz nicht gefunden"));

        net.setStatus(newStatus);
    
        if (newStatus == GhostNetStatus.BERGUNG_BEVORSTEHEND || newStatus == GhostNetStatus.GEBORGEN) {
            net.setRecoveryName(name);
            net.setRecoveryPhone(phone);
        }
    
        return repository.save(net);
    }
    public void deleteGhostNet(Long id) {
     repository.deleteById(id);
    }
}
