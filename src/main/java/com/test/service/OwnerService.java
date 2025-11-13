package com.test.service;

import java.util.List;

import com.test.entity.Owner;
import com.test.entity.PgPlace;

public interface OwnerService {
	
	Owner saveOwner(Owner o);
	PgPlace addPlaceByOwner(Long ownerId,PgPlace p);
	List<PgPlace> getAllPgPlacesByOwnerId(Long OwnerId);
	void changeStatusOfPg (Long ownerId,Long pgId);
	PgPlace editPgPlaceByOwner (Long ownerId,PgPlace pg);
	void deletePgPlaceByOwner (Long OwnerId,Long pgId);
}
