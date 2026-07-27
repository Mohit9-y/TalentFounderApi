package com.example.talent.dto;

import com.example.talent.entity.Role;
import com.example.talent.entity.SkillRating;
import com.example.talent.entity.User;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.util.ArrayList;
import java.util.List;

public class CandidateRequestDto {

    private String fullName;

    private String email;

    private String password;

    private String headline;

    private String  githubUrl;

    private List<SkillRating> skillRatings = new ArrayList<>();


    public CandidateRequestDto() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public List<SkillRating> getSkillRatings() {
        return skillRatings;
    }

    public void setSkillRatings(List<SkillRating> skillRatings) {
        this.skillRatings = skillRatings;
    }
}
