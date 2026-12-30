package org.yearup.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.*;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

@RestController
@RequestMapping("/profile")
@CrossOrigin
public class ProfileController {

    private final ProfileService profileService;
    private final UserService userService;

    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

   /*  @GetMapping
    public ResponseEntity<Profile> getProfile(@AuthenticationPrincipal User user) {
        Profile profile = profileService.getProfileByUserId(user.getId());
        return ResponseEntity.ok(profile);
    } */

    @GetMapping
    public ResponseEntity<Profile> getProfile(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).build();
        }
        System.out.println("authentication = " + authentication);
        System.out.println("principal = " + authentication.getPrincipal());
        String username = authentication.getName();
        User user = userService.getByUserName(username);

        if (user == null) {
            return ResponseEntity.status(404).build();
        }

        Profile profile = profileService.getProfileByUserId(user.getId());
        return ResponseEntity.ok(profile);


        // System.out.println("Principal: " + authentication.getPrincipal());
        // System.out.println("Authentication: " + authentication);

    }


    @PutMapping
    //@PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Profile> updateProfile(
            @RequestBody Profile updatedProfile,
            Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).build();
        }

        String username = authentication.getName();
        User user = userService.getByUserName(username);

        if (user == null) {
            return ResponseEntity.status(404).build();
        }

        Profile profile = profileService.getProfileByUserId(user.getId());

        if (profile == null) {
            return ResponseEntity.status(404).build();
        }

// check this condition and throw an error if not true. updatedProfile.getUserId() == user.getId()
        if (profile.getUserId() != user.getId() )
        {
            System.out.println("profile.getuserid = " + profile.getUserId());
            System.out.println("user.getid = " + user.getId());
            throw new IllegalArgumentException("User Ids do not match!");
        }

        Profile profile2 = profileService.updateProfile(user.getId(), updatedProfile);
        return ResponseEntity.ok(profile2);
    }
    /*
    @PutMapping
    public ResponseEntity<Profile> updateProfile(Integer userId,
            @RequestBody Profile updatedProfile) {
        Profile profile = profileService.updateProfile(userId, updatedProfile);
        return ResponseEntity.ok(profile);
    }
    */

}