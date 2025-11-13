package com.test.daoImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.PgPlaceDao;
import com.test.entity.PgPlace;
import com.test.repository.PgPlaceRepository;

@Repository
public class PgPlaceDaoImpl implements PgPlaceDao
{
	@Autowired
	private PgPlaceRepository pgPlaceRepo;
	
	@Override
	public PgPlace savePgPlace(PgPlace pgPlace) {
		// TODO Auto-generated method stub
		return pgPlaceRepo.save(pgPlace);
	}

	@Override
	public PgPlace getPgPlaceById(Long id) {
		// TODO Auto-generated method stub
		return pgPlaceRepo.findById(id).orElse(null);
	}

	@Override
	public List<PgPlace> getAllPgPlaces() {
		// TODO Auto-generated method stub
		return pgPlaceRepo.findAll();
	}

	@Override
	public List<PgPlace> getPgPlacesByCity(String city) {
		// TODO Auto-generated method stub
		return pgPlaceRepo.findByCity(city);
	}

	@Override
	public List<PgPlace> getPgPlacesByLocality(String locality) {
		// TODO Auto-generated method stub
		return pgPlaceRepo.findByLocality(locality);
	}

	@Override
	public List<PgPlace> getPgPlacesByOwnerId(Long ownerId) {
		// TODO Auto-generated method stub
		return pgPlaceRepo.findByOwnerId(ownerId);
	}

	@Override
	public void deletePgPlace(Long id) {
		// TODO Auto-generated method stub
		pgPlaceRepo.deleteById(id);
		
	}

}
