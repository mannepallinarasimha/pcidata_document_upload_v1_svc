package com.wu.onep.dms.pcidata.upload.beans;


import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Data
@ToString
public class StatementDetailsBean {

    private String customerId;
    private String docType;

    private String docSubType;

    private String countryCode;

    private String statementType;
    private String statementMonth;
    private String statementYear;
    private String statementFrequency;
    private String accountNumber;
    private LocalDate statementBeginDate;
    private LocalDate statementEndDate;
    private String languageCode;
    private String userToken;
    private String cardNumber;

}

