package com.example.talent.entity;

import jakarta.persistence.*;

@Entity
public class Interviewer {
    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private User user;

    private String workEmail;

    private String currentCompany;

    private String designation;

    private int yearsOfExperience;

    private String linkedinUrl;

    private String githubUrl;

    private String bio;

    public Interviewer() {}

    public Interviewer(String workEmail, String currentCompany, String designation, int yearsOfExperience, String linkedinUrl, String githubUrl, String bio, User user) {
        this.workEmail = workEmail;
        this.currentCompany = currentCompany;
        this.designation = designation;
        this.yearsOfExperience = yearsOfExperience;
        this.linkedinUrl = linkedinUrl;
        this.githubUrl = githubUrl;
        this.bio = bio;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getWorkEmail() {
        return workEmail;
    }

    public void setWorkEmail(String workEmail) {
        this.workEmail = workEmail;
    }

    public String getCurrentCompany() {
        return currentCompany;
    }

    public void setCurrentCompany(String currentCompany) {
        this.currentCompany = currentCompany;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}
