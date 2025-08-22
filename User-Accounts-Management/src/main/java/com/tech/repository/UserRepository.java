package com.tech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.tech.entity.User;

import jakarta.transaction.Transactional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

	@Modifying
	@Transactional
	@Query("update User set activeSwitch=:#{#status} where userId=:#{#exUserId}")
	public void updateUserAccStatus(Integer exUserId, String status);

}
