package com.dooh.cpp.utils;
import com.dooh.cpp.data.PlayEventDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PlayEventRepository extends MongoRepository<PlayEventDocument, String> {}
