package org.yearup.controllers;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ResponseEntity<Profile> getProfile(Authentication authentication) {
        Long userId = getUserId(authentication);
        Profile profile = profileService.getProfileByUserId(userId);
        return ResponseEntity.ok(profile);
    }

    @PutMapping
    public ResponseEntity<Profile> updateProfile(
            Authentication authentication,
            @RequestBody Profile updatedProfile) {

        Long userId = getUserId(authentication);
        Profile profile = profileService.updateProfile(userId, updatedProfile);
        return ResponseEntity.ok(profile);
    }

    private Long getUserId(Authentication authentication) {
        // Example: if your UserDetails stores the user ID
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        return userDetails.getId();
    }
}