package org.sammy.mapper;

import org.sammy.data.model.GatePass;
import org.sammy.data.model.Types;
import org.sammy.data.model.Visitor;
import org.sammy.dto.request.GenerateVisitorEntryCodeRequest;

import java.time.LocalDateTime;

public class GatePassMapper {

    public static GatePass map(GenerateVisitorEntryCodeRequest generateVisitorEntryCodeRequest) {

        GatePass entryPass =  new  GatePass();
        Visitor visitor = new Visitor();
        visitor.setName(generateVisitorEntryCodeRequest.getVisitorsName());
        visitor.setPhoneNumber(generateVisitorEntryCodeRequest.getVisitorPhone());
        visitor.setPurposeOfVisit(generateVisitorEntryCodeRequest.getPurposeOfComing());

        entryPass.setResidentEmail(generateVisitorEntryCodeRequest.getResidentEmail());
        entryPass.setValid(true);
        entryPass.setDateGenerated(LocalDateTime.now());
        entryPass.setVisitor(visitor);
        entryPass.setValidTill(entryPass.getDateGenerated().plusHours(3).toLocalTime());
        entryPass.setPassType(Types.ENTRY);
        return entryPass;
    }


//    public static
}
