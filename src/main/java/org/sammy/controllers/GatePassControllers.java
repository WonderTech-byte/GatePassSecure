package org.sammy.controllers;


import org.sammy.dto.request.ExitCodeRequest;
import org.sammy.dto.request.GenerateVisitorEntryCodeRequest;
import org.sammy.dto.response.ApiResponse;
import org.sammy.services.GateAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class GatePassControllers {

    @Autowired
    GateAccessService gateAccessService;

    @PostMapping("resident/generateCode/")
    public ApiResponse generateEntryCode(@RequestBody GenerateVisitorEntryCodeRequest generateVisitorEntryCodeRequest) {
        try {
            return new ApiResponse(true, HttpStatus.CREATED.name(), gateAccessService.generateVisitorEntryCode(generateVisitorEntryCodeRequest));
        } catch (Exception e) {
            return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), new ResponseEntity<>(HttpStatus.BAD_REQUEST).getBody());
        }
    }


    @PatchMapping("resident/{email}/disablecode/{code}")
    public ApiResponse disableCode(@PathVariable("email") String email, @PathVariable("code") String code) {
        try {
            return new ApiResponse(true, HttpStatus.CREATED.name(), gateAccessService.disableCode(code, email));
        } catch (Exception e) {
            return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), new ResponseEntity<>(HttpStatus.BAD_REQUEST).getBody());
        }
    }


    @PostMapping("resident/exitcode/")
    public ApiResponse createExitCode(@RequestBody ExitCodeRequest exitCodeRequest) {
        try {
            return new ApiResponse(true, HttpStatus.CREATED.name(), gateAccessService.generateExitCode(exitCodeRequest.getEntryCode(), exitCodeRequest.getResidentEmail()));
        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage(), new ResponseEntity<>(HttpStatus.BAD_REQUEST).getBody());
        }
    }

}