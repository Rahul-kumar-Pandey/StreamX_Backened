package com.Streamx.ActivityService.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.Streamx.ActivityService.model.Activity;

@Repository
public interface ActivityRepository extends MongoRepository<Activity, Long>{

}
