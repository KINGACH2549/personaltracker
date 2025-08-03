package com.trackanywhere.personaltracker.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trackanywhere.personaltracker.delegates.UserDelegate;
import jakarta.xml.bind.DatatypeConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ETag;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;

public class ETagGenerator {

    private final static Logger LOGGER =  LoggerFactory.getLogger(UserDelegate.class);

    public static ETag generateETag(Object object) {

        try{
            return Objects.requireNonNull(ETag.create(generateContentHash(object)));
        } catch (Exception e){
            LOGGER.error(e.getMessage());
        }

        return null;
    }

    private static String generateContentHash(Object object) throws JsonProcessingException, NoSuchAlgorithmException {
        ObjectMapper mapper = new ObjectMapper();
        byte[] bytes = mapper.writeValueAsBytes(object);
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(bytes);
        return DatatypeConverter.printHexBinary(digest);
    }
}
