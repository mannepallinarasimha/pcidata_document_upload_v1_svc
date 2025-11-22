package com.wu.onep.dms.pcidata.upload.service.impl;

import com.wu.onep.dms.pcidata.upload.models.UserDetails;
import com.wu.onep.dms.pcidata.upload.repositories.UserRepository;
import com.wu.onep.dms.pcidata.upload.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import static javax.crypto.Cipher.SECRET_KEY;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private static final String ALGORITHM = "AES";
    private static final String SECRET_KEY = "MySecretKey123"; // Must be 16 characters for AES-128

    /**
     * @param users
     */
    @Override
    public List<UserDetails> createUsers(List<UserDetails> users) {
//        List<UserDetails> response = new ArrayList<>();
//        for(UserDetails user: users){
//            user.setPassword(encrypt(user.getPassword()));
//            response.add(userRepository.save(user));
//        }
        return userRepository.saveAll(users);
    }

    public static String encrypt(String plainText) {
        try {
            SecretKeySpec key = new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            throw new RuntimeException("Error encrypting password", e);
        }
    }

    public static String decrypt(String encryptedText) {
        try {
            SecretKeySpec key = new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
            return new String(decryptedBytes);
        } catch (Exception e) {
            throw new RuntimeException("Error decrypting password", e);
        }
    }

}
