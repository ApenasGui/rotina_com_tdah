package com.apenasgui.rotina_com_tdah.Services;

import com.apenasgui.rotina_com_tdah.Entities.Mission;
import com.apenasgui.rotina_com_tdah.Repositories.MissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class MissionService {

    @Autowired
    private MissionRepository missionRepository;

    public List<Mission> findAll(){
        return missionRepository.findAll();
    }

    public Mission findById(Long id){
        Optional<Mission> objetoMission = missionRepository.findById(id);
        return objetoMission.get();
    }
}
