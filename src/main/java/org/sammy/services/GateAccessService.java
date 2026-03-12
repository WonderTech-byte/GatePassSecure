package org.sammy.services;

import org.jspecify.annotations.NonNull;
import org.sammy.data.model.GatePass;
import org.sammy.data.model.Resident;
import org.sammy.data.model.Types;
import org.sammy.data.model.Visitor;
import org.sammy.data.repositories.GatePassRepository;
import org.sammy.data.repositories.ResidentRepository;
import org.sammy.data.util.CodeGenerator;
import org.sammy.dto.request.GenerateVisitorEntryCodeRequest;
import org.sammy.dto.response.GenerateCodeResponse;
import org.sammy.exception.GatePassDoesNotExistException;
import org.sammy.exception.ResidentDoNotExistException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class GateAccessService {

    @Autowired
    private ResidentRepository residentRepository;

    @Autowired
    private GatePassRepository gatePassRepository;


    public String disableCode(String code, String email){
        Optional<Resident> resident = Optional.of(residentRepository.findByEmail(email).orElseThrow(()-> new ResidentDoNotExistException("Resident do not exist")));
        Optional<GatePass> gatePass = Optional.of(gatePassRepository.findByCode(code).orElseThrow(() -> new GatePassDoesNotExistException("Gate Pass Does Not Exist")));
        gatePass.get().setValid(false);
        gatePassRepository.save(gatePass.get());
        return "disabled successfully";
    }

    public GenerateCodeResponse generateExitCode(String code, String residentEmail){
        Optional<Resident> resident = Optional.of(residentRepository.findByEmail(residentEmail).orElseThrow(()-> new ResidentDoNotExistException("Resident do not exist")));
        GatePass exitcode = exitCode(code,residentEmail);
        gatePassRepository.save(exitcode);
        GenerateCodeResponse response = new GenerateCodeResponse();

        GenerateCodeResponse generateCodeResponse = GenerateCodeResponse(exitcode.getPassType(), exitcode, resident);
        return generateCodeResponse;
    }

    private static GenerateCodeResponse GenerateCodeResponse(Types exitcode, GatePass code, Optional<Resident> resident) {
        GenerateCodeResponse generateCodeResponse = new GenerateCodeResponse();
        return getGenerateCodeResponse(exitcode, code, resident, generateCodeResponse);
    }

    private static GenerateCodeResponse getGenerateCodeResponse(Types exitcode, GatePass code, Optional<Resident> resident, GenerateCodeResponse generateCodeResponse) {
        generateCodeResponse.setCodeType(exitcode.name());
        generateCodeResponse.setCode(code.getCode());
        generateCodeResponse.setCreatedAT(code.getDateGenerated().toString());
        generateCodeResponse.setDestination(resident.get().getHouseAddress());
        generateCodeResponse.setResidentName(resident.get().getName());
        generateCodeResponse.setValidTill(code.getValidTill().toString());
        return generateCodeResponse;
    }

    public GenerateCodeResponse generateVisitorEntryCode(GenerateVisitorEntryCodeRequest generateVisitorEntryCodeRequest){
        GatePass entryPass =  new  GatePass();
        Visitor visitor = new Visitor();

        Optional<Resident> resident = Optional.of(residentRepository.findById(
                generateVisitorEntryCodeRequest.getResidentEmail()
        ).orElseThrow(()-> new ResidentDoNotExistException("Resident do not exist")));

        visitor.setName(generateVisitorEntryCodeRequest.getVisitorsName());
        visitor.setPhoneNumber(generateVisitorEntryCodeRequest.getVisitorPhone());
        visitor.setPurposeOfVisit(generateVisitorEntryCodeRequest.getPurposeOfComing());

        mapToGatePass(generateVisitorEntryCodeRequest, entryPass, visitor);

        gatePassRepository.save(entryPass);
        GenerateCodeResponse generateCodeResponse = GenerateCodeResponse(Types.ENTRY, entryPass, resident);
        return generateCodeResponse;

    }

    private static void mapToGatePass(GenerateVisitorEntryCodeRequest generateVisitorEntryCodeRequest, GatePass entryPass, Visitor visitor) {
        entryPass.setResidentEmail(generateVisitorEntryCodeRequest.getResidentEmail());
        entryPass.setValid(true);
        entryPass.setCode(CodeGenerator.generateCode());
        entryPass.setDateGenerated(LocalDateTime.now());
        entryPass.setVisitor(visitor);
        entryPass.setValidTill(LocalTime.of(3, 0));
        entryPass.setPassType(Types.ENTRY);
    }


    private GatePass exitCode(String code, String residentEmail){
        Optional<Resident> resident = Optional.of(residentRepository.findByEmail(residentEmail).orElseThrow(()-> new ResidentDoNotExistException("Resident do not exist")));

        Optional<GatePass> gatePass = Optional.of(gatePassRepository.findByCode(code).orElseThrow(() -> new GatePassDoesNotExistException("pass does not exist")));
        GatePass  exitCode = new  GatePass();
        exitCode.setValid(true);
        exitCode.setCode(CodeGenerator.generateCode());
        exitCode.setResidentEmail(residentEmail);
        exitCode.setVisitor(gatePass.get().getVisitor());
        exitCode.setPassType(Types.EXIT);
        exitCode.setDateGenerated(LocalDateTime.now());
        exitCode.setValidTill(exitCode.getDateGenerated().toLocalTime().plusHours(5));
        exitCode.setResidentEmail(resident.get().getEmail());
        return exitCode;
    }


}
