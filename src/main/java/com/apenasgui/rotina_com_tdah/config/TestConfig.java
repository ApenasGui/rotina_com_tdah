package com.apenasgui.rotina_com_tdah.config;

import com.apenasgui.rotina_com_tdah.Entities.Mission;
import com.apenasgui.rotina_com_tdah.Entities.User;
import com.apenasgui.rotina_com_tdah.Repositories.MissionRepository;
import com.apenasgui.rotina_com_tdah.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MissionRepository missionRepository;

    @Override
    public void run(String... args) throws Exception {
        User user1 = new User(null, "guinose", "guinose@teste.com", "teste_password");
        User user2 = new User(null, "melzinha", "mel@email.teste", "teste001");

        Mission mission1 = new Mission(null, "Estudar", "Sentar e estudar nem que seja por 10 minutos", user1);
        Mission mission2 = new Mission(null, "Ler", "ler 15 minutinhos", user2);
        Mission missions3 = new Mission(null, "Relaxar", "Pausa merecida", user2);
        Mission mission4 = new Mission(null, "Testar", "Testando addMission", null);

        user1.addMission(mission4);
        userRepository.saveAll(Arrays.asList(user1, user2));
        missionRepository.saveAll(Arrays.asList(mission1, mission2, missions3, mission4));
    }


}
