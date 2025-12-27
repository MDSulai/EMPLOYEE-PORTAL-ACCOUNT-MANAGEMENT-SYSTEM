package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)   
    public Profile addProfile(@RequestBody Profile profile) {
        return profileService.addProfile(profile);
    }

    @GetMapping
    public List<Profile> getAllProfiles() {
        return profileService.getAllProfiles();
    }

    @GetMapping("/{id}")
    public Profile getProfileById(@PathVariable int id) {
        return profileService.getProfileById(id);
    }

    @PutMapping("/{id}")
    public Profile updateProfile(
            @PathVariable int id,
            @RequestBody Profile profile) {
        return profileService.updateProfile(id, profile);
    }

    @GetMapping("/name/{name}")
    public List<Profile> getProfileByName(@PathVariable String name) {
        return profileService.getProfilesByName(name);
    }

    @GetMapping("/search/{name}/{address}")
    public List<Profile> getProfilesByNameAndAddress(
            @PathVariable String name,
            @PathVariable String address) {
        return profileService.getProfilesByNameAndAddress(name, address);
    }
}
