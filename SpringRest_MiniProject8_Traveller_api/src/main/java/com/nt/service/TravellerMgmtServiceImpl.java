package com.nt.service;

import java.util.ArrayList;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.TravellerEntity;
import com.nt.exception.TravellerNotFoundException;
import com.nt.repository.ITravellerRepo;
import com.nt.vo.TravellerVo;
import java.util.List;


@Service
public class TravellerMgmtServiceImpl  implements ITravellerMgmtService{
      
	@Autowired
	private ITravellerRepo travellerRepo;
	
	
	
	@Override
	public String registerTraveller(TravellerVo vo) {
		
		//covert vo to Entity
		
		TravellerEntity entity =new TravellerEntity();
		BeanUtils.copyProperties(vo, entity);
		
		//set required data
		entity.setCreatedBy(System.getProperty("user.name"));
		int idVal=travellerRepo.saveTraveller(entity);
		return "Traveller is saved with id value :: "+idVal;
		
		
		//set required data
		
	}
	@Override
	public List<TravellerVo> showAllTravellers() {

	    // get entity list from DAO
	    List<TravellerEntity> listEntity = travellerRepo.findAll();

	    // create VO list
	    List<TravellerVo> listVO = new ArrayList<>();

	    // convert using for-loop (NOT stream)
	    for (TravellerEntity entity : listEntity) {
	        TravellerVo vo = new TravellerVo();
	        BeanUtils.copyProperties(entity, vo);
	        listVO.add(vo);
	    }

	    return listVO;
	}
	@Override
	public List<TravellerVo> showAllTravellerById() {

	    // get entity list from DAO
	    List<TravellerEntity> listEntity = travellerRepo.findAll();

	    // create VO list
	    List<TravellerVo> listVO = new ArrayList<>();

	    // convert using for-loop
	    for (TravellerEntity entity : listEntity) {
	        TravellerVo vo = new TravellerVo();
	        BeanUtils.copyProperties(entity, vo);
	        listVO.add(vo);
	    }

	    return listVO;
	}
	@Override
	public TravellerVo showTravellerById(int  id) {

	    TravellerEntity entity = travellerRepo.getTravellerById(id);

	    if (entity == null) {
	        throw new TravellerNotFoundException("Traveller not found with id: " + id);
	    }

	    TravellerVo vo = new TravellerVo();
	    BeanUtils.copyProperties(entity, vo);

	    return vo;
	    
	
	
}
}