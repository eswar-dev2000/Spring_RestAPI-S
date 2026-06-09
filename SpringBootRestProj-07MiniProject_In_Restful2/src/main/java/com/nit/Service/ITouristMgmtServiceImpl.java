package com.nit.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Reposistory.ITouristRepo;
import com.nit.entity.Tourist;

@Service
public class ITouristMgmtServiceImpl implements ITouristMgmtService {
	@Autowired
	private ITouristRepo TRepo;

	@Override
	public String registerTourist(Tourist tourist) {
		int idVal = TRepo.save(tourist).getTid();
		return "Tourist is Register having this Id" + idVal;
	}

	@Override
	public List<Tourist> saveAllTourists(List<Tourist> tourists) {
		return TRepo.saveAll(tourists);
	}
	@Override
	 public Tourist getTouristById(Integer id) {
	        return TRepo.findById(id)
	                   .orElseThrow(() -> new RuntimeException("Tourist not found with id: " + id));
	    }

	@Override
	public List<Tourist> findAllTourist() {
		List<Tourist> list = TRepo.findAll();
		list.sort((t1, t2) -> t1.getTid().compareTo(t2.getTid()));
		return list;
	}
	@Override 
	 public Tourist updateNameAndCity(Integer id, String name, String city) {

	        Tourist tourist = TRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Tourist not found"));

	        tourist.setTname(name);
	        tourist.setCity(city);

	        return TRepo.save(tourist);

}
	
	@Override
	  public Tourist partialUpdate(Integer id, Tourist data) {

	        Tourist existing = TRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Tourist not found"));

	        // Update only non-null fields
	        if (data.getTname() != null)
	            existing.setTname(data.getTname());

	        if (data.getCity() != null)
	            existing.setCity(data.getCity());

	        if (data.getPackageType() != null)
	            existing.setPackageType(data.getPackageType());

	        if (data.getBurget() != null)
	            existing.setBurget(data.getBurget());

	        return TRepo.save(existing);
	    }
	@Override
	 public String deleteTourist(Integer id) {

	        if (!TRepo.existsById(id)) {
	            throw new RuntimeException("Tourist not found with id: " + id);
	        }

	        TRepo.deleteById(id);
	        return "Tourist deleted successfully with id: " + id;
	    }
}
