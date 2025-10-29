package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.manager;
import com.nit.repository.IMangRepository;

@Service
public class managerimplements implements IMangService {

	@Autowired
	private IMangRepository imr;
	@Override
	
	public String SaveData(manager mang) {
	Integer id=imr.save(mang).getId();
		return "saved Data Successfully::"+id;
	}
	@Override
	public List<manager> showallData() {
		return imr.findAll();
	
	}
	@Override
	public manager findData(Integer id) {
		manager mang=imr.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid id"));
		return mang;
	}
	@Override
	public String DeleteData(Integer id) {
	imr.deleteById(id);
		return "deleted data successfully"+id;
	}
}
