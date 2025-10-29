package com.nit.service;

import java.util.List;

import com.nit.entity.manager;

public interface IMangService {

	public String SaveData(manager mang);
	public List<manager> showallData();
	public manager findData(Integer id);
	public String DeleteData(Integer id);
}
