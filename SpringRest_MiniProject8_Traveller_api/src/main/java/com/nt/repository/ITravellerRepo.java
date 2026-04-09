package com.nt.repository;

import java.util.List;

import com.nt.entity.TravellerEntity;

public interface ITravellerRepo {
	

	public int saveTraveller(TravellerEntity entity);

	 public List<TravellerEntity> findAll();

	 TravellerEntity getTravellerById(int id);
	
	

}
