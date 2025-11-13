package com.test.daoImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.TenantDao;
import com.test.entity.Tenant;
import com.test.repository.TenantRepository;

@Repository
public class TenantDaoImpl implements TenantDao 
{
	@Autowired
	private TenantRepository tenantRepo;
	
	
	@Override
	public Tenant saveTenant(Tenant t) {
		// TODO Auto-generated method stub
		return tenantRepo.save(t);
	}

	@Override
	public Tenant getTenantById(Long id) {
		// TODO Auto-generated method stub
		return tenantRepo.findById(id).orElse(null);
	}

	@Override
	public List<Tenant> getAllTenants() {
		// TODO Auto-generated method stub
		return tenantRepo.findAll ();
	}

	

	@Override
	public void deleteTenant(Long id) {
		// TODO Auto-generated method stub
		tenantRepo.deleteById (id);
	}

}
