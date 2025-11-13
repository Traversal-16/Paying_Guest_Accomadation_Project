package com.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.entity.Owner;

public interface OwnerRepository extends JpaRepository<Owner, Long>{

}
