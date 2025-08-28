package com.vc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vc.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>{

	User findByuserId(int id);
	

}
