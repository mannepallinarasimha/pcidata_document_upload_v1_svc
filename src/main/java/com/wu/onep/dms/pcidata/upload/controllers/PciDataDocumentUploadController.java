package com.wu.onep.dms.pcidata.upload.controllers;

import com.wu.onep.dms.pcidata.upload.beans.StatementDetailsBean;
import com.wu.onep.dms.pcidata.upload.beans.StatementDetailsResponse;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@AllArgsConstructor
@Slf4j
public class PciDataDocumentUploadController {

    @PostMapping(value = "v1/dms/pcidata/upload", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<StatementDetailsResponse> uploadEStatement(
        @RequestHeader(value="x-wu-externalRefId", required = true) final String xWuExternalRefId,
        @RequestHeader(value="x-api-key", required = false) final String xApiKey,
        @RequestHeader(value="username", required = false) final String username,
        @RequestHeader(value="password", required = false) final String password,
        @RequestPart(required = true, name="statementDetails")@NonNull final StatementDetailsBean statementDetailsBean,
        @RequestPart(required = true, name="file")@NonNull final MultipartFile file
    ){

        log.info("start upload e-statement");


        log.info("end upload e-statement");
        return null;
    }

}
