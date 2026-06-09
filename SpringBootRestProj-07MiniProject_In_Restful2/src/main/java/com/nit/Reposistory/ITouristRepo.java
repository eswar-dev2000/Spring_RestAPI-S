package com.nit.Reposistory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.Tourist;

public interface ITouristRepo extends  JpaRepository<Tourist, Integer>{

}
