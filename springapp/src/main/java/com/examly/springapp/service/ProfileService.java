package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Profile;

public interface ProfileService {
    Profile addProfile(Profile profile);
    List<Profile> getAllProfiles();
    Profile getProfileById(int id);
    Profile updateProfile(int id, Profile profile);
    List<Profile> getProfilesByName(String name);
List<Profile> getProfilesByNameAndAddress(String name, String address);


   
}
