package com.wu.onep.dms.pcidata.upload.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name="DMS_USER")
public class UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ID")
    private Integer id;

    @Column(name="USER_NAME")
    private String username;

    @Column(name="USER_PASSWORD")
    private String password;
}
