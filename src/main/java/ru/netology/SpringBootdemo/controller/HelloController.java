package ru.netology.SpringBootdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.SpringBootdemo.profile.SystemProfile;

@RestController
@RequestMapping("/")
public class HelloController {
    private SystemProfile profile;

    public HelloController(SystemProfile profile) {
        this.profile = profile;
    }

    @GetMapping("profile")
    public String getProfile() {
        return profile.getProfile();
    }
}
