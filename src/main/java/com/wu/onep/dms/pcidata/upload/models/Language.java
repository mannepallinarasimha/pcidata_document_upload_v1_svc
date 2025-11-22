package com.wu.onep.dms.pcidata.upload.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name="ESTATEMENT_LANGUAGE")
public class Language {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ID")
    private Integer id;

    @Column(name="LANGUAGE_CODE")
    private String languageCode;

    @Column(name="LANGUAGE")
    private String language;

}
