package org.sammy.dto.response;


import lombok.Data;

@Data
public class GenerateCodeResponse {

    private String code;
    private String ResidentName;
    private String codeType;
    private String ValidTill;
    private String createdAT;
    private String destination;
}
