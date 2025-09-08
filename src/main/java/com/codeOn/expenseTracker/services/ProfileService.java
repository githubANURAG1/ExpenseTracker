package com.codeOn.expenseTracker.services;


import com.codeOn.expenseTracker.Constants.Resources;
import com.codeOn.expenseTracker.dto.ProfileDTO;
import com.codeOn.expenseTracker.entity.ProfileEntity;
import com.codeOn.expenseTracker.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final EmailService emailService;

    public ProfileDTO registerProfile(ProfileDTO profileDTO) throws Exception {
        try{
            ProfileEntity newProfile = toEntity(profileDTO);
            newProfile.setActivationToken(UUID.randomUUID().toString());
            String subject= "Please, Activate your Profile";
            String link= Resources.link+newProfile.getActivationToken();
            String body= "Please click on this link to activate your profile: "+ link;
            try{
                emailService.sendEmail(profileDTO.getEmail(),subject,body);
            }
            catch(Exception e){
                log.error("unable to send Email while registering profile"+e);
                throw new Exception("Unable to send Email");
            }
            newProfile=profileRepository.save(newProfile);
            return toDTO(newProfile);
        }
        catch (BadRequestException e){
            throw new BadRequestException("Unable to register Profile, pls check the credentials");
        }

    }

    public ProfileEntity toEntity(ProfileDTO profileDTO){
        return ProfileEntity.builder()
                .id(profileDTO.getId())
                .fullName(profileDTO.getFullName())
                .email(profileDTO.getEmail())
                .password(profileDTO.getPassword())
                .profileImageUrl(profileDTO.getProfileImageUrl())
                .createdAt(profileDTO.getCreatedAt())
                .updatedAt(profileDTO.getUpdatedAt())
                .build();
    }

    public ProfileDTO toDTO(ProfileEntity profileEntity){
        return ProfileDTO.builder()
                .id(profileEntity.getId())
                .fullName(profileEntity.getFullName())
                .email(profileEntity.getFullName())
                .password(profileEntity.getPassword())
                .profileImageUrl(profileEntity.getProfileImageUrl())
                .createdAt(profileEntity.getCreatedAt())
                .updatedAt(profileEntity.getUpdatedAt())
                .build();
    }


    public ProfileDTO activateProfile(String activationToken) throws BadRequestException {
        Optional<ProfileEntity> profile=profileRepository.findByActivationToken(activationToken);
        if(profile.get()!=null){
            ProfileEntity profileEntity=profile.get();
            profileEntity.setIsActive(true);
            profileRepository.save(profileEntity);
            return toDTO(profile.get());
        }
        else{
            throw new BadRequestException("unable to find Token");
        }
    }
}
