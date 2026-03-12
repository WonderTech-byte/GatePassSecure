package org.sammy.data.repositories;

import org.sammy.data.model.Resident;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResidentRepository extends MongoRepository<Resident,String> {

    Resident existsResidentByEmailOrPhoneNumber(String email, String phoneNumber);

    Optional<Resident> findByEmail(String email);
}
