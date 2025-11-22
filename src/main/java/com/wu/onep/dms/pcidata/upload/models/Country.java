package com.wu.onep.dms.pcidata.upload.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name="COUNTRY_MASTER")
public class Country {

    @Id
    @Column(name="COUNTRY_CODE")
    private String countryCode;

    @Column(name="COUNTRY_NAME")
    private String countryName;

    @Column(name="DOCUMENT_CLASS")
    private String documentClass;

    @Column(name="CLASS_ID")
    private String classId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="REGION_ID")
    private Region region;
}
