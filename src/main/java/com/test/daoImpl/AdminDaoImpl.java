package com.test.daoImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.AdminDao;
import com.test.entity.Admin;
import com.test.repository.AdminRepository;

@Repository
public class AdminDaoImpl implements AdminDao 
{
	@Autowired
	private AdminRepository adminRepo;

	@Override
	public Admin saveAdmin(Admin a) 
	{
		// TODO Auto-generated method stub
		return adminRepo.save(a);
	}

	@Override
	public Admin getAdminById(Long id) {
		// TODO Auto-generated method stub
		return adminRepo.findById(id).orElse(null);
	}

	@Override
	public List<Admin> getAllAdmins() {
		// TODO Auto-generated method stub
		return adminRepo.findAll();
	}

	@Override
	public void deleteAdmin(Long id) {
		// TODO Auto-generated method stub
		adminRepo.deleteById(id);
	}

}
