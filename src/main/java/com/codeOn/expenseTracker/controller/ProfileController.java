package com.codeOn.expenseTracker.controller;

import com.codeOn.expenseTracker.dto.ProfileDTO;
import com.codeOn.expenseTracker.services.ProfileService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.BadLocationException;

import static org.springframework.web.servlet.function.ServerResponse.status;

@Slf4j
@RestController
@RequestMapping("/profile")
@AllArgsConstructor
public class ProfileController {
    private final ProfileService profileService;

    @PostMapping("/registerProfile")
    public ResponseEntity<ProfileDTO>  registerProfile(@RequestBody ProfileDTO profileDTO) throws Exception  {
            log.info("registerProfile_Controller");
            ProfileDTO profile= profileService.registerProfile(profileDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(profile);
    }

    @GetMapping("/activateProfile")
    public ResponseEntity<String> activateProfile(@RequestParam String activationToken) throws BadRequestException {
        log.info("activateProfile");
        try{
            profileService.activateProfile(activationToken);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Profile has been activated Successfully");
        }
        catch (BadRequestException e){
            log.error("Cannot find the activation Token");
            throw new  BadRequestException(e);
        }

    }

}
