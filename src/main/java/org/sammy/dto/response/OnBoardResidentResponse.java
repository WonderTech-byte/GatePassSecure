package org.sammy.dto.response;

import lombok.Data;

@Data
public class OnBoardResidentResponse {

    private String residentId;
    private String dateRegistered;
    private String residentName;
    private String houseAddress;

}
