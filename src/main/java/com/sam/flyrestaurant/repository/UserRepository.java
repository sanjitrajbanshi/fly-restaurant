package com.sam.flyrestaurant.repository;


import com.sam.flyrestaurant.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
