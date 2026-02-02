package com.apenasgui.rotina_com_tdah.Repositories;

import com.apenasgui.rotina_com_tdah.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
}
