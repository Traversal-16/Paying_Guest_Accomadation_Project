package com.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.entity.Tenant;

public interface TenantRepository extends JpaRepository<Tenant, Long>{

}
