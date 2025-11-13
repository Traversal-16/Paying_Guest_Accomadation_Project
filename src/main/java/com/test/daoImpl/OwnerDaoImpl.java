package com.test.daoImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.OwnerDao;
import com.test.entity.Owner;
import com.test.repository.OwnerRepository;

@Repository
public class OwnerDaoImpl implements OwnerDao
{
	@Autowired
	private OwnerRepository ownerRepo;
	
	@Override
	public Owner saveOwner(Owner o) {
		// TODO Auto-generated method stub
		return ownerRepo.save(o);
	}

	@Override
	public Owner getOwnerById(Long id) {
		// TODO Auto-generated method stub
		return ownerRepo.findById(id).orElse(null);
	}

	@Override
	public List<Owner> getAllOwners() {
		// TODO Auto-generated method stub
		return ownerRepo.findAll();
	}

	@Override
	public void deleteOwner(Long id) {
		// TODO Auto-generated method stub
		ownerRepo.deleteById(id);
	}
}
