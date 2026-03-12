package org.sammy.dto.request;

import lombok.Data;

@Data
public class GenerateVisitorEntryCodeRequest {
    private String residentEmail;
    private String visitorPhone;
    private String purposeOfComing;
    private String VisitorsName;
    private int duration;
}
