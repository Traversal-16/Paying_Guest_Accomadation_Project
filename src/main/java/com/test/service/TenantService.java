package com.test.service;

import java.util.List;

import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.entity.Tenant;

public interface TenantService 
{
	Tenant saveTenant (Tenant t);
	List<PgPlace> getAllPgPlaceAvailableInCity (String city); 
	List<PgPlace> getAllPgPlaceAvailableInLocality (String locality);
	PgPlace getPgPlaceById (Long id);
	Owner getOwnerBypgId (Long pgId);
	Tenant optForPg (Long tenantId,Long pgId);

}
