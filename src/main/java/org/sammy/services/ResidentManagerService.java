package org.sammy.services;


import org.sammy.data.model.Resident;
import org.sammy.data.repositories.ResidentRepository;
import org.sammy.dto.response.ResidentResponse;
import org.sammy.mapper.ResidentByEmail;
import org.sammy.mapper.ResidentMapper;
import org.sammy.dto.request.OnboardResidentRequest;
import org.sammy.dto.response.OnBoardResidentResponse;
import org.sammy.exception.ResidentAlreadyExistException;
import org.sammy.exception.ResidentDoNotExistException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ResidentManagerService {

    @Autowired
    private ResidentRepository residentRepository;


    public OnBoardResidentResponse onBoardResident(OnboardResidentRequest onboardResidentRequest){
        Resident resident = ResidentMapper.map(onboardResidentRequest);
        checkDuplicate(resident);
        residentRepository.save(resident);
        return ResidentMapper.map(resident);
    }

    private void checkDuplicate(Resident resident){
        boolean isExist = residentRepository.findAll().stream().anyMatch(existingResident -> existingResident.equals(resident));
        if(isExist) throw new ResidentAlreadyExistException("Resident already exists");
    }

    public String deleteResident(String residentId){
        Optional<Resident> resident = Optional.of(residentRepository.findById(residentId).orElseThrow(
                () -> new ResidentDoNotExistException("Resident does not exist")));
        residentRepository.delete(resident.get());
        return "delete successfull";
    }

    public List<OnBoardResidentResponse> viewAllResident(){
        return residentRepository.findAll().stream()
                .map(resident -> ResidentMapper.map(resident)).toList();
    }

    private void validateCheckForDuplicate(Resident resident){
      boolean isNotValid =  residentRepository.findAll().stream()
                .anyMatch(existingResident -> existingResident.getEmail().equals(resident.getEmail()) || existingResident.getPhoneNumber().equals(resident.getPhoneNumber()));
      if(isNotValid)throw new ResidentAlreadyExistException("Resident Exist Exception");
    }

    public String disabledResident(String email){
        Optional<Resident> resident = Optional.of(residentRepository.findByEmail(email)
                .orElseThrow(() -> new ResidentDoNotExistException("Resident does not exist")));
        resident.get().setEnabled(false);
        if(!resident.get().isEnabled()) return "resident already disabled";
        residentRepository.save(resident.get());
        return "disabled successfull";
    }

    public String enabledResident(String email){
        Optional<Resident> resident = Optional.of(residentRepository.findByEmail(email)
                .orElseThrow(() -> new ResidentDoNotExistException("Resident does not exist")));
        if(resident.get().isEnabled()) return "resident already enabled";
        resident.get().setEnabled(true);
        residentRepository.save(resident.get());
        return "enable successfull";
    }


    public ResidentResponse viewResidentByEmail(String email) {
        Optional<Resident> resident = Optional.of(residentRepository.findByEmail(email)
                .orElseThrow(() -> new ResidentDoNotExistException("Resident does not exist")));
        return ResidentByEmail.map(resident.get());
    }


}
