package com.itp.rest;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/season-api")
public class SeasonFinderRestOpController {

	//endpoint1
	@GetMapping("/display")
	public ResponseEntity<String> showSeasonName(){
		System.out.println("SeasonFinderRestOpController.showSeasonName()");
		//find season
		String season=null;
		LocalDate Id=LocalDate.now();
		int month=Id.getMonthValue();
		if(month >= 1 && month <= 3) {
		    season = "Winter Season";
		} else if(month >= 4 && month <= 7) {
		    season = "Summer Season";
		} else {
		    season = "Rainy Season";
		}
		//write output to consumer app;
		return new ResponseEntity<String>(season,HttpStatus.OK);
		
		
	}
	 // ✅ POST - add season
    @PostMapping("/add")
    public ResponseEntity<String> addSeason(@RequestBody String season) {
        System.out.println("POST: addSeason()");
        
        // dummy logic (no DB)
        return new ResponseEntity<>("Season Added: " + season, HttpStatus.CREATED);
    }

    // ✅ DELETE - delete season
    @DeleteMapping("/delete/{name}")
    public ResponseEntity<String> deleteSeason(@PathVariable String name) {
        System.out.println("DELETE: deleteSeason()");
        
        // dummy logic (no DB)
        return new ResponseEntity<>("Season Deleted: " + name, HttpStatus.OK);
    }
    //Update -delete season
    @PutMapping("/update/{name}")
    public ResponseEntity<String>
    updateSeason(@PathVariable String name,@RequestBody String newSeason)
    {
    	System.out.println("SeasonFinderRestOpController.updateSeason()");
   	return  new ResponseEntity<>("Season Updated: "+name+" ->"+newSeason,HttpStatus.OK);
    	
    }
}
