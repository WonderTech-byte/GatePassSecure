package org.sammy.controllers;

import org.sammy.dto.request.OnboardResidentRequest;
import org.sammy.dto.response.ApiResponse;
import org.sammy.dto.response.OnBoardResidentResponse;
import org.sammy.exception.ResidentAlreadyExistException;
import org.sammy.services.ResidentManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ResidentControllers {

    @Autowired
    ResidentManagerService residentManagerService;

    @PostMapping("/resident/")
    public ApiResponse onboardResident(@RequestBody OnboardResidentRequest  onboardResidentRequest){
       try {
           return new ApiResponse(true,HttpStatus.CREATED.name(), residentManagerService.onBoardResident(onboardResidentRequest));
       } catch (Exception e) {
           return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), new ResponseEntity<>(HttpStatus.BAD_REQUEST).getBody());

       }
    }

    @GetMapping("/resident/{email}")
   public ApiResponse viewResident(@PathVariable("email") String email){
        try {
            return new ApiResponse(true, HttpStatus.OK.name(),residentManagerService.viewResidentByEmail(email));
        } catch (Exception e) {
            return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), new ResponseEntity<>(HttpStatus.BAD_REQUEST).getBody());
        }
    }

    @PatchMapping("/resident/disable/{email}")
    public ApiResponse disableResident(@PathVariable("email") String email){
        try {
            return new ApiResponse(true, HttpStatus.OK.name(),residentManagerService.disabledResident(email));
        } catch (Exception e) {
            return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), new ResponseEntity<>(HttpStatus.BAD_REQUEST).getBody());
        }
    }

    @PatchMapping("/resident/enable/{email}")
    public ApiResponse enableResident(@PathVariable("email") String email){
        try {
            return new ApiResponse(true, HttpStatus.OK.name(),residentManagerService.enabledResident(email));
        } catch (Exception e) {
            return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), new ResponseEntity<>(HttpStatus.BAD_REQUEST).getBody());
        }
    }

    @GetMapping("/resident/all")
    public List<OnBoardResidentResponse> viewAllResidents(){
        return residentManagerService.viewAllResident();
    }

}
