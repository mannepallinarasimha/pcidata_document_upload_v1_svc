package com.wu.onep.dms.pcidata.upload.repositories;

import com.wu.onep.dms.pcidata.upload.models.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserDetails, Integer> {

    Optional<UserDetails> findByUsernameAndPassword(String userName, String password);
}
