package org.sammy.data.repositories;

import org.sammy.data.model.GatePass;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GatePassRepository extends MongoRepository<GatePass,String> {
    Optional<GatePass> findByCode(String code);
}
