package com.nt.service;

import java.util.List;

import com.nt.vo.TravellerVo;

public interface ITravellerMgmtService {

	public String registerTraveller(TravellerVo vo);

	List<TravellerVo> showAllTravellers();



	List<TravellerVo> showAllTravellerById();

	public TravellerVo showTravellerById(int id);

	  
	
}
