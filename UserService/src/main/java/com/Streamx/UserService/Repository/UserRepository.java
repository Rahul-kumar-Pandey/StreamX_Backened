package com.Streamx.UserService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Streamx.UserService.Model.EntityUser;

@Repository
public interface UserRepository extends JpaRepository<EntityUser, Long>{

	Boolean existsByEmail(String email);
	
}
