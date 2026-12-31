package org.yearup.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

//Make this a RestController
//Map to profile table
//CrossOrigin to communicate with front/backend
@RestController
@RequestMapping("/profile")
@CrossOrigin
public class ProfileController {

    //Initialize profileService and serviceService to add to the constructor
    private ProfileService profileService;
    private UserService userService;

    //Generate constructor for profile
    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    //GetMapping = Select
    @GetMapping("")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Profile> getUser(Principal principal) {
        // Get the logged-in username
        String userName = principal.getName();

        // Find the user in the database
        User user = userService.getByUserName(userName);

        // Get the user's ID
        int userId = user.getId();

        // Retrieve the user's profile
        Profile profile = profileService.getByUserId(userId);

        // Return the user with HTTP 200 OK
        return ResponseEntity.ok(profile);
    }

    //PutMapping = Update
    @PutMapping("")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Profile> updateProfile(
            Principal principal,
            @RequestBody Profile profile) {
        // Get the logged-in username
        String userName = principal.getName();

        // Find the user
        User user = userService.getByUserName(userName);

        // Get the user's ID
        int userId = user.getId();

        // Update the user's profile
        Profile updatedProfile = profileService.update(userId, profile);

        // Return the updated profile with HTTP 200 OK
        return ResponseEntity.ok(updatedProfile);
    }
}
