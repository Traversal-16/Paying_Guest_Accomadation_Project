package com.test.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.dao.AdminDao;
import com.test.dao.OwnerDao;
import com.test.dao.PgPlaceDao;
import com.test.dao.TenantDao;
import com.test.entity.Admin;
import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.entity.Tenant;
import com.test.exception.ResourceNotFoundException;
import com.test.service.AdminService;


@Service
public class AdminServiceImpl implements AdminService 
{
	@Autowired
    private AdminDao adminDao;

    @Autowired
    private OwnerDao ownerDao;

    @Autowired
    private TenantDao tenantDao;

    @Autowired
    private PgPlaceDao pgPlaceDao;
	
	
	@Override
	public Admin saveAdmin(Admin a) {
		// TODO Auto-generated method stub
		return adminDao.saveAdmin(a);
	}

	@Override
	public List<Admin> getAllAdmins() {
		// TODO Auto-generated method stub
		return adminDao.getAllAdmins();
	}

	@Override
	public List<Owner> getAllOwners() {
		// TODO Auto-generated method stub
		return ownerDao.getAllOwners();
	}

	@Override
	public List<PgPlace> getAllPgPlaces() {
		// TODO Auto-generated method stub
		return pgPlaceDao.getAllPgPlaces();
	}

	@Override
	public List<Tenant> getAllTenants() {
		// TODO Auto-generated method stub
		return tenantDao.getAllTenants();
	}

	@Override
	public void deleteOwner(Long id) {
		// TODO Auto-generated method stub
		Owner o=ownerDao.getOwnerById(id);
		if(o==null)
		{
			throw new ResourceNotFoundException("Owner with id : "+id+" is not found !");
		}
		ownerDao.deleteOwner(id);
		
	}
	@Override
	public void deleteTenant(Long id) {
		// TODO Auto-generated method stub
		Tenant t=tenantDao.getTenantById(id);
		if(t==null)
		{
			throw new ResourceNotFoundException("Tenant with id : "+id+" is not found !");
		}
		tenantDao.deleteTenant(id);
		
	}

}
