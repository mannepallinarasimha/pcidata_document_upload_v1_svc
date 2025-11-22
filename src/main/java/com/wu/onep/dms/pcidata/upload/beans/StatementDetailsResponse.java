package com.wu.onep.dms.pcidata.upload.beans;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StatementDetailsResponse {

    private String dmsDocRefNumber;
    private String signedCloudFrontUrl;
}
