package com.test.service;

import java.util.List;

import com.test.entity.Owner;
import com.test.entity.PgPlace;

public interface PgPlaceService 
{
	List<PgPlace> getPgPlaceByCity (String city);
	List<PgPlace> getPgPlaceByLocality (String locality);
	PgPlace getPgPlaceDetailsById (Long id);
	Owner getOwnerDetailsByPgId (Long id);
}
