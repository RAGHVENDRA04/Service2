package com.tourism.Service2.Repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.tourism.Service2.pojos.Request;

public interface RequestRepo extends CrudRepository<Request, Integer>{
	public List<Request>findAll();
	public Request findByrequestid(int requestid);

}
