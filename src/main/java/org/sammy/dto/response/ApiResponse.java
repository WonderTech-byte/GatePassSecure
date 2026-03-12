package org.sammy.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class ApiResponse {
    private boolean success;
    private String message;
    private Object data;

}
