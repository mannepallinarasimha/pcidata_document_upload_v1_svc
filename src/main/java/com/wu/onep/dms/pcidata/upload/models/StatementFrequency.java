package com.wu.onep.dms.pcidata.upload.models;

import lombok.ToString;

@ToString
public enum StatementFrequency {
    WEEKLY("WEEKLY"),
    BIWEEKLY("BIWEEKLY"),
    MONTHLY("MONTHLY"),
    YEARLY("YEARLY");

    private String value;
    StatementFrequency(String value){
        this.value=value;
    }

}
