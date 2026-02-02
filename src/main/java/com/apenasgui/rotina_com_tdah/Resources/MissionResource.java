package com.apenasgui.rotina_com_tdah.Resources;

import com.apenasgui.rotina_com_tdah.Entities.Mission;
import com.apenasgui.rotina_com_tdah.Services.MissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/missions")
public class MissionResource {

    @Autowired
    private MissionService missionService;

    @GetMapping
    public ResponseEntity<List<Mission>> findAll(){
        List<Mission> missionList = missionService.findAll();
        return ResponseEntity.ok().body(missionList);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Mission> findById(@PathVariable Long id){
        Mission mission = missionService.findById(id);
        return ResponseEntity.ok().body(mission);
    }
}
