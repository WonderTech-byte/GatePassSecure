package org.sammy.mapper;

import lombok.Data;
import org.sammy.data.model.Resident;
import org.sammy.dto.response.ResidentResponse;


public class ResidentByEmail {

    public static ResidentResponse map(Resident resident){
        ResidentResponse response = new ResidentResponse();
        response.setName(resident.getName());
        response.setEmail(resident.getEmail());
        response.setPhoneNumber(resident.getPhoneNumber());
        response.setEnabled(resident.isEnabled());
        response.setHouseAddress(resident.getHouseAddress());
        response.setDateRegistered(resident.getDateRegistered());
        return response;
    }
}
