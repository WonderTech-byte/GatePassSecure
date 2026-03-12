package org.sammy.dto.request;

import lombok.Data;

@Data
public class OnboardResidentRequest {

    private String name;
    private String phone;
    private String email;
    private String address;

}
