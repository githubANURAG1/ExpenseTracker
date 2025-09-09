package com.codeOn.expenseTracker.controller;

import com.codeOn.expenseTracker.dto.AuthDTO;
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

import java.util.Map;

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
    public ResponseEntity<String> activateProfile(@RequestParam("activationToken") String activationToken) throws BadRequestException {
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

    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>> loginUser(@RequestBody AuthDTO authDTO) throws Exception {
        if(profileService.isActive(authDTO.getEmail())){
             return ResponseEntity.status(HttpStatus.ACCEPTED).body(profileService.authenticateUserandGenerateToken(authDTO));
        }
        else{
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message","Account is not Active for: "+authDTO.getEmail()));
        }
    }

}
