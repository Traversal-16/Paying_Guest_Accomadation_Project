package com.test.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.dao.PgPlaceDao;
import com.test.dao.TenantDao;
import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.entity.Tenant;
import com.test.exception.AvailabiltyException;
import com.test.exception.ResourceNotFoundException;
import com.test.exception.TenantAgeException;
import com.test.service.TenantService;

@Service
public class TenantServiceImpl implements TenantService
{
	@Autowired
    private PgPlaceDao pgPlaceDao;
    
    @Autowired
    private TenantDao tenantDao;
	@Override
	public Tenant saveTenant(Tenant t) {
		// TODO Auto-generated method stub
		if(t.getAge()<18)
		{
			throw new TenantAgeException("AGE OF THE TENANT MUST BE ABOVE 18 YEARS.");
		}
		return tenantDao.saveTenant(t);
	}

	@Override
	public List<PgPlace> getAllPgPlaceAvailableInCity(String city) {
		// TODO Auto-generated method stub
		
		List<PgPlace> pg=pgPlaceDao.getPgPlacesByCity(city);
		if(pg==null)
		{
			throw new ResourceNotFoundException("No PG details with city : "+city);
		}
		List<PgPlace> availablePgPlaces=new ArrayList<>();
		for(PgPlace p:pg)
		{
			if(p.isAvailable())
			{
				availablePgPlaces.add(p);
			}
		}
		
		return availablePgPlaces;
	}

	@Override
	public List<PgPlace> getAllPgPlaceAvailableInLocality(String locality) {
		// TODO Auto-generated method stub
		List<PgPlace> pg=pgPlaceDao.getPgPlacesByLocality(locality);
		if(pg==null)
		{
			throw new ResourceNotFoundException("No PG details with locality : "+locality);
		}
		List<PgPlace> availablePgPlaces=new ArrayList<>();
		for(PgPlace p:pg)
		{
			if(p.isAvailable())
			{
				availablePgPlaces.add(p);
			}
		}
		
		return availablePgPlaces;
	}

	@Override
	public PgPlace getPgPlaceById(Long id) {
		// TODO Auto-generated method stub
		PgPlace p= pgPlaceDao.getPgPlaceById(id);
		if(p==null)
		{
			throw new ResourceNotFoundException("PG with PgId : "+id+" is not found !");
		}
		return p;
	}

	@Override
	public Owner getOwnerBypgId(Long pgId) {
		// TODO Auto-generated method stub
		PgPlace pg=pgPlaceDao.getPgPlaceById(pgId);
		if(pg==null)
		{
			throw new ResourceNotFoundException("PG with PgId : "+pgId+" is not found !");
		}
	
		if(pg.isAvailable())
		{
			return pg.getOwner();
		}
		else
		{
			throw new AvailabiltyException("PG with pgId : "+pgId+" is not available !");
		}
	}

	@Override
	public Tenant optForPg(Long tenantId, Long pgId) {
		// TODO Auto-generated method stub
		PgPlace pg=pgPlaceDao.getPgPlaceById(pgId);
		Tenant tenant=tenantDao.getTenantById(tenantId);
		if(pg==null ||tenant==null || !pg.isAvailable())
		{
			throw new ResourceNotFoundException("PG with PgId : "+pgId+" is not found !");
		}
		pg.getTenants().add(tenant);
		return tenant;
	}

}
