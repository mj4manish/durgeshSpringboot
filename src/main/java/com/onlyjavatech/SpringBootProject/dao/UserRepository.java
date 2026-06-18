package com.onlyjavatech.SpringBootProject.dao;

import com.onlyjavatech.SpringBootProject.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

// is repo ko autowire declare krke use kr skte hai  Usererpo ka varible declare krke autowire lga do and use it in a
// controller  to save db  and WE CAN ALSO CALL IT IN A MAIN Application  aur test mai b use kr skte hai

public interface UserRepository extends JpaRepository<User, Integer> {


}