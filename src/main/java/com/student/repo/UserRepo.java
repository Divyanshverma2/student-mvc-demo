package com.student.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.entity.User;
@Repository
public interface UserRepo extends JpaRepository<User, Long> {

	User findAllById(Long id);

	


	

}
