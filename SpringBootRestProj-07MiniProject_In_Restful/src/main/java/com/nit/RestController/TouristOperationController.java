package com.nit.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpStatusCodeException;

import com.nit.Service.ITouristMgmtService;
import com.nit.entity.Tourist;

@RestController
@RequestMapping("/Tourist-api")
public class TouristOperationController {
	@Autowired
	private ITouristMgmtService tService;

	@PostMapping("/Register")
	public ResponseEntity<String> enrollerTourist(@RequestBody Tourist tourist) {
		try {
			// use service
			String msg = tService.registerTourist(tourist);
			return new ResponseEntity<String>(msg, HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<String>("problem in tourist Enrollment", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}// Method close

	@PostMapping("/saveAll")
	public String saveAll(@RequestBody List<Tourist> tourists) {
		tService.saveAllTourists(tourists);
		return "All tourists saved successfully";
	}
	
	 @GetMapping("/find/{id}")
	    public Tourist getTourist(@PathVariable Integer id) {
	        return tService.getTouristById(id);
	    }

	@PostMapping("/findAll")
	public ResponseEntity<?> displayTourist() {
		try {
			List<Tourist> list = tService.findAllTourist();
			return new ResponseEntity<List<Tourist>>(list, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>("Problem in fetching Tourists", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	 @PutMapping("/update/{id}/{name}/{city}")
	    public Tourist updateNameCity(@PathVariable Integer id,
	                                 @PathVariable String name,
	                                 @PathVariable String city) {

	        return tService.updateNameAndCity(id, name, city);
	    }
	 
	 @PatchMapping("/update/{id}")
	 public Tourist partialUpdate(@PathVariable Integer id,
	                              @RequestBody Tourist data) {
	     return tService.partialUpdate(id, data);
	 }
	 @DeleteMapping("/delete/{id}")
	 public String deleteTourist(@PathVariable Integer id) {
	     return tService.deleteTourist(id);
	 }
}
