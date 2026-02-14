package com.week.plan.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.week.plan.model.OrganizerTask;

public interface OrganizerRepository extends MongoRepository<OrganizerTask , String>{

}
