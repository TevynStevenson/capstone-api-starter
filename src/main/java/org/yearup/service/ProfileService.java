package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService {
    private final ProfileRepository profileRepository;

    //Generate constructor for profile
    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile getByUserId(int userId) {
        return profileRepository.findByUserId(userId);
    }

    //Add method to create a new profile
    public Profile create(Profile profile) {
        return profileRepository.save(profile);
    }

    public Profile update(int userId, Profile profile) {

        //Initialize existing profile
        Profile existing = profileRepository.findByUserId(userId);

        //add if statement for if the profile exists already
        if (existing == null) {
            existing = new Profile();
            existing.setUserId(userId);
        }

        //Fields to update new profile
        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setPhone(profile.getPhone());
        existing.setEmail(profile.getEmail());
        existing.setAddress(profile.getAddress());
        existing.setCity(profile.getCity());
        existing.setState(profile.getState());
        existing.setZip(profile.getZip());

        return profileRepository.save(existing);
    }
}
