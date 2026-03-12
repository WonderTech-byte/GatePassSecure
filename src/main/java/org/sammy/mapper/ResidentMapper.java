package org.sammy.mapper;

import org.sammy.data.model.Resident;
import org.sammy.dto.request.OnboardResidentRequest;
import org.sammy.dto.response.OnBoardResidentResponse;
import org.sammy.dto.response.ResidentResponse;

import java.time.LocalDateTime;

public class ResidentMapper {

    public static Resident map(OnboardResidentRequest onboardResidentRequest) {
        Resident resident = new Resident();
        resident.setName(onboardResidentRequest.getName());
        resident.setEmail(onboardResidentRequest.getEmail());
        resident.setPhoneNumber(onboardResidentRequest.getPhone());
        resident.setDateRegistered(LocalDateTime.now());
        resident.setHouseAddress(onboardResidentRequest.getAddress());
        return resident;
    }

    public static OnBoardResidentResponse map(Resident resident) {
        OnBoardResidentResponse onBoardResidentResponse = new OnBoardResidentResponse();
        onBoardResidentResponse.setResidentId(resident.getId());
        onBoardResidentResponse.setResidentName(resident.getName());
        onBoardResidentResponse.setDateRegistered(resident.getDateRegistered().toString());
        onBoardResidentResponse.setHouseAddress(resident.getHouseAddress());
        return  onBoardResidentResponse;
    }



}
