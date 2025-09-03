package com.consultorio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.consultorio.entity.Citas;

public interface CitasRepository extends JpaRepository<Citas, Integer> {

}
