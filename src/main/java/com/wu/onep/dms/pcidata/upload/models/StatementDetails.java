package com.wu.onep.dms.pcidata.upload.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name="DMS_ESTATEMENT")
public class StatementDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ID")
    private Integer id;

    @Column(name="application_source")
    private String applicationSource;

    @Column(name="application_channel")
    private String applicationChannel;

    @Column(name="country_code")
    private String countryCode;

    @Column(name="doc_type")
    private String docType;

    @Column(name="doc_sub_type")
    private String docSubType;

    @Column(name="customer_id")
    private String customerId;

    @Column(name="user_token")
    private String userToken;

    @Column(name="card_number")
    private String cardNumber;

    @Column(name="statement_type")
    private String statementType;

    @Column(name="statement_frequency")
    @Enumerated(EnumType.STRING)
    private StatementFrequency statementFrequency;

    @Column(name="month")
    private Integer month;

    @Column(name="year")
    private Integer year;

    @Column(name="language_code")
    private String languageCode;

    @Column(name="s3Key")
    private String s3Key;

    @Column(name="mime_type")
    private String mimeType;

    @Column(name="doc_ref_number")
    private String docRefNumber;

    @Column(name="start_date")
    private LocalDate startDate;

    @Column(name="end_date")
    private LocalDate endDate;

    @Column(name="searchable")
    private Boolean searchable;

    @Column(name="binary_size")
    private Integer binarySize;

    @Column(name="version_id")
    private String versionId;

    @Column(name="`DELETE`")
    private Boolean isDelete;

    @Column(name="date_modified")
    private LocalDateTime dateModified;

    @Column(name="date_created")
    private LocalDateTime dateCreated;

    @Column(name="is_doc_processed")
    private Boolean isDocProcessed;

    @Column(name="is_update_processed")
    private Boolean isUpdateProcessed;

    @Column(name="meta_data_processed")
    private Boolean isMetaDataUpdatedInS3;

    @Transient
    private String signedCloudFrontUrl;
}
