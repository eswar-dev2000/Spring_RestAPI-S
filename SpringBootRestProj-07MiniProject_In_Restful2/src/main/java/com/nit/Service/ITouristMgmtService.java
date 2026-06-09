package com.nit.Service;

import java.util.List;

import com.nit.entity.Tourist;

public interface ITouristMgmtService {
public String registerTourist(Tourist tourist);
public List<Tourist> findAllTourist();
public List<Tourist> saveAllTourists(List<Tourist> tourists);
public Tourist getTouristById(Integer id);
public Tourist updateNameAndCity(Integer id, String name, String city);
public Tourist partialUpdate(Integer id, Tourist data);
public String deleteTourist(Integer id);
}
