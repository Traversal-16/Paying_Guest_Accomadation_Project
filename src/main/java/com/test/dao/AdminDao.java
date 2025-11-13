package com.test.dao;

import java.util.List;

import com.test.entity.Admin;

public interface AdminDao {
	
	Admin saveAdmin(Admin  a);
	Admin getAdminById (Long id);
	List<Admin> getAllAdmins();
	void deleteAdmin (Long id);
}
