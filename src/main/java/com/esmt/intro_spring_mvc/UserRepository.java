package com.esmt.intro_spring_mvc;

import com.esmt.intro_spring_mvc.dto.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
