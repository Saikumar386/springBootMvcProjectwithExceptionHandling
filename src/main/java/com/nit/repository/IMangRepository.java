package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.entity.manager;

@Repository
public interface IMangRepository extends JpaRepository<manager,Integer> {

}
