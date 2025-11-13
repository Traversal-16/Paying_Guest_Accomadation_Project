package com.test.dao;

import java.util.List;

import com.test.entity.Tenant;

public interface TenantDao 
{
	Tenant saveTenant (Tenant t);
	Tenant getTenantById (Long id);
	List<Tenant> getAllTenants ();
	void deleteTenant (Long id);
}
