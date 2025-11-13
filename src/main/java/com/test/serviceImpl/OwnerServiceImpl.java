package com.test.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.dao.OwnerDao;
import com.test.dao.PgPlaceDao;
import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.entity.Tenant;
import com.test.exception.ResourceNotFoundException;
import com.test.service.OwnerService;

@Service
public class OwnerServiceImpl implements OwnerService 
{
	@Autowired
	private OwnerDao ownerDao;
	@Autowired
	private PgPlaceDao pgPlaceDao;
	@Override
	public Owner saveOwner(Owner owner) 
	{	    
		if (owner.getPgPlaces() != null) {
	        for (PgPlace pg : owner.getPgPlaces()) {
	            pg.setOwner(owner); 

	            if (pg.getTenants() != null) {
	                for (Tenant tenant : pg.getTenants()) {
	                    tenant.setPgPlace(pg); 
	                }
	            }
	        }
	    }

	    return ownerDao.saveOwner(owner); 
	}


	@Override
	public PgPlace addPlaceByOwner(Long ownerId, PgPlace p) {
		// TODO Auto-generated method stub
		Owner o=ownerDao.getOwnerById(ownerId);
		if(o!=null)
		{
			p.setOwner(o);
			return pgPlaceDao.savePgPlace(p);
		}
		else
		{
			throw new ResourceNotFoundException("Owner with id : "+ownerId+" isn't Found !");
		}
	}

	@Override
	public List<PgPlace> getAllPgPlacesByOwnerId(Long OwnerId) {
		// TODO Auto-generated method stub
		List<PgPlace>l=pgPlaceDao.getPgPlacesByOwnerId(OwnerId);
		if(l==null)
		{
			throw new ResourceNotFoundException("Owner with id : "+OwnerId+" isn't Found !");
		}
		return l;
	}

	@Override
	public void changeStatusOfPg(Long ownerId, Long pgId) {
		// TODO Auto-generated method stub
		 PgPlace pg = pgPlaceDao.getPgPlaceById(pgId);
	        if (pg != null && pg.getOwner().getId().equals(ownerId)) {
	            pg.setAvailable(!pg.isAvailable()); // toggle availability
	            pgPlaceDao.savePgPlace(pg);
	        }
	        else
	        {
	        	throw new ResourceNotFoundException("Owner with id : "+ownerId+" and having pgPlace with id : "+pgId+" isn't Found !");
	        }
		
	}

	@Override
	public PgPlace editPgPlaceByOwner(Long ownerId, PgPlace pg) {
		// TODO Auto-generated method stub
		 PgPlace existing = pgPlaceDao.getPgPlaceById(pg.getId());
	        if (existing != null && existing.getOwner().getId().equals(ownerId)) {
	            existing.setCity(pg.getCity());
	            existing.setLocality(pg.getLocality());
	            existing.setRentAmount(pg.getRentAmount());
	            existing.setAvailable(pg.isAvailable());
	            return pgPlaceDao.savePgPlace(existing);
	        }
	        else
	        {
	        	throw new ResourceNotFoundException("Owner with id : "+ownerId+" and having pgPlace with id : "+pg.getId()+" isn't Found !");
	        }
	}

	@Override
	public void deletePgPlaceByOwner(Long OwnerId, Long pgId) {
		// TODO Auto-generated method stub
		PgPlace pg = pgPlaceDao.getPgPlaceById(pgId);
        if (pg != null && pg.getOwner().getId().equals(OwnerId)) {
            pgPlaceDao.deletePgPlace(pgId);
        }
        else
        {
        	throw new ResourceNotFoundException("Owner with id : "+OwnerId+" and having pgPlace with id : "+pgId+" isn't Found !");
        }
		
	}

}
