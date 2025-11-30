package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospringboot.model.Motor;

/**
 * Antarmuka Repository untuk entitas Motor.
 * Menyediakan operasi CRUD standar untuk data Motor.
 */
@Repository
public interface MotorRepository extends JpaRepository<Motor, String> {
}
