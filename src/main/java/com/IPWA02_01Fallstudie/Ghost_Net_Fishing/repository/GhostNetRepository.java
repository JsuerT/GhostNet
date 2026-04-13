package com.IPWA02_01Fallstudie.Ghost_Net_Fishing.repository;

import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GhostNetRepository extends JpaRepository<GhostNet, Long> {
}
