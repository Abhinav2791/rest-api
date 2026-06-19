package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.registration;

@Repository
public interface registrationrepository extends JpaRepository<registration,Long>{


	Optional<registration> findByEmail(String email);

	void deleteByEmail(String email);

	

}
