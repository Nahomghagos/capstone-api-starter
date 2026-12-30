package org.yearup.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
@PreAuthorize("isAuthenticated()")
public class profileController {
    private final ProfileService profileService;
    private final UserService userService;

    public profileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }
    @GetMapping
    public Profile getProfile(Principal principal) {
        User user = userService.getByUserName(principal.getName());
        return profileService.getById(user.getId());
    }

}


