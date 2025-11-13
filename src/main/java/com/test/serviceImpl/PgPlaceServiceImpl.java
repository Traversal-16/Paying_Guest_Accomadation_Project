package com.test.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.dao.PgPlaceDao;
import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.exception.ResourceNotFoundException;
import com.test.service.PgPlaceService;

@Service
public class PgPlaceServiceImpl implements PgPlaceService 
{
	@Autowired
	private PgPlaceDao pgPlaceDao;
	
	@Override
	public List<PgPlace> getPgPlaceByCity(String city) {
		// TODO Auto-generated method stub
		List<PgPlace>l=pgPlaceDao.getPgPlacesByCity(city);
		if(l==null)
		{
			throw new ResourceNotFoundException("No Pg Details for city : "+city);
		}
		return l;
	}

	@Override
	public List<PgPlace> getPgPlaceByLocality(String locality) {
		// TODO Auto-generated method stub
		List<PgPlace>l= pgPlaceDao.getPgPlacesByLocality(locality);
		if(l==null)
		{
			throw new ResourceNotFoundException("No Pg Details for locality : "+locality);
		}
		return l;
	}

	@Override
	public PgPlace getPgPlaceDetailsById(Long id) {
		// TODO Auto-generated method stub
		PgPlace p= pgPlaceDao.getPgPlaceById(id);
		if(p==null)
		{
			throw new ResourceNotFoundException("PG with PgId : "+id+" is not found !");
		}
		return p;
	}

	@Override
	public Owner getOwnerDetailsByPgId(Long id) {
		// TODO Auto-generated method stub
		 PgPlace pg = pgPlaceDao.getPgPlaceById(id);
	     if (pg != null) 
	     {
	    	 return pg.getOwner();
	     }
	     else
	     {
	    	 throw new ResourceNotFoundException("PG with PgId : "+id+" is not found !");
	     }
	}

}
