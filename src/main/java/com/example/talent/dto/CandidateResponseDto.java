package com.example.talent.dto;

import com.example.talent.entity.Candidate;
import com.example.talent.entity.SkillRating;
import com.example.talent.entity.User;

import java.util.ArrayList;
import java.util.List;

public class CandidateResponseDto {

    private String fullName;

    private String email;

    private String headline;

    private String  githubUrl;

    private List<SkillRating> skillRatings = new ArrayList<>();

    public CandidateResponseDto() {
    }

    public CandidateResponseDto(String fullName, String email, String headline, String githubUrl, List<SkillRating> skillRatings) {
        this.fullName = fullName;
        this.email = email;
        this.headline = headline;
        this.githubUrl = githubUrl;
        this.skillRatings = skillRatings;
    }

    public CandidateResponseDto(Candidate candidate, User user){
        this.fullName = user.getFullName();
        this.email = user.getEmail();
        this.headline = candidate.getHeadline();
        this.githubUrl = candidate.getGithubUrl();
        this.skillRatings = candidate.getSkillRatings();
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
