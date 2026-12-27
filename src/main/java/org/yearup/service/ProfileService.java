package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    //addeded this new method
    public Profile getProfileByUserId(Integer userId) {
        return profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    //added this new method
    public Profile updateProfile(Integer userId, Profile updatedProfile) {
        Profile existing = getProfileByUserId(userId);

        existing.setFirstName(updatedProfile.getFirstName());
        existing.setLastName(updatedProfile.getLastName());
        existing.setPhone(updatedProfile.getPhone());
        existing.setEmail(updatedProfile.getEmail());
        existing.setAddress(updatedProfile.getAddress());
        existing.setEmail(updatedProfile.getCity());
        existing.setEmail(updatedProfile.getState());
        existing.setEmail(updatedProfile.getZip());

        return profileRepository.save(existing);
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }
}
