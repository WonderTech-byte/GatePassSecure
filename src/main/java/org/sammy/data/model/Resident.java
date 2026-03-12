package org.sammy.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document (collection = "resident")
public class Resident {

    @Id
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private String houseAddress;
    private boolean isEnabled = true;
    private LocalDateTime dateRegistered =  LocalDateTime.now();



    @Override
    public boolean equals(Object object) {
        if(object instanceof Resident resident){
            return this.getEmail().equals(resident.getEmail()) || this.getPhoneNumber().equals(resident.getPhoneNumber());
        }return false;
    }
}
