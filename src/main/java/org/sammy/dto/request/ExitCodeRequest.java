package org.sammy.dto.request;


import lombok.Data;

@Data
public class ExitCodeRequest {
    private String entryCode;
    private String residentEmail;
}
