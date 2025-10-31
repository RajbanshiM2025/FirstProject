package com.nextstep.service;

import java.util.List;

import com.nextstep.model.Emodel;


public interface Works {
	public void insert(Emodel model) throws Exception;
	public List<Emodel> getDetails() throws Exception ;
	public void delete(int id) throws Exception ;
    public Emodel getUserById(int id);
	public void update(int id, Emodel model);
	public List<Emodel> search(String name) throws Exception ;

}
