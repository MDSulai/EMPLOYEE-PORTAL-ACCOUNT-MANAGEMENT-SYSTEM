package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo profileRepository;

    @Override
    public Profile addProfile(Profile profile) {
        return profileRepository.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    @Override
    public Profile getProfileById(int id) {
        return profileRepository.findById(id).orElse(null);
    }

    @Override
public Profile updateProfile(int id, Profile profile) {
    Profile existing = profileRepository.findById(id).orElseThrow();
    existing.setFirstName(profile.getFirstName());
    existing.setLastName(profile.getLastName());
    existing.setAddress(profile.getAddress());
    existing.setDob(profile.getDob());
    existing.setGender(profile.getGender());
    return profileRepository.save(existing);
}

   @Override
public List<Profile> getProfilesByName(String name) {
    return profileRepository.findByFirstName(name);
}

@Override
public List<Profile> getProfilesByNameAndAddress(String name, String address) {
    return profileRepository.findByFirstNameAndAddress(name, address);
}


}
