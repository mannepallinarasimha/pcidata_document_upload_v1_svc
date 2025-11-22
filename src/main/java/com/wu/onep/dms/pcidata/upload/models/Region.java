package com.wu.onep.dms.pcidata.upload.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name="REGION_MASTER")
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="REGION_ID")
    private Integer id;

    @Column(name="REGION_NAME")
    private String regionName;

    @Column(name="OBJECT_STORE")
    private String objectStore;
}
