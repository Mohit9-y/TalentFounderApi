package com.example.talent.dto;

import com.example.talent.entity.Role;
import com.example.talent.entity.SkillRating;
import com.example.talent.entity.User;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.util.ArrayList;
import java.util.List;

public class RecruiterRequestDto {


    private String fullName;

    private String email;

    private String password;

    private String companyName;

    private String jobTitle;

    private String companyWebsite;

    private String linkedinUrl;

    private String workEmail;

    private String companyDescription;

    private int monthlyCandidateViews;

    public RecruiterRequestDto() {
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

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompanyWebsite() {
        return companyWebsite;
    }

    public void setCompanyWebsite(String companyWebsite) {
        this.companyWebsite = companyWebsite;
    }

    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
    }

    public String getWorkEmail() {
        return workEmail;
    }

    public void setWorkEmail(String workEmail) {
        this.workEmail = workEmail;
    }

    public String getCompanyDescription() {
        return companyDescription;
    }

    public void setCompanyDescription(String companyDescription) {
        this.companyDescription = companyDescription;
    }

    public int getMonthlyCandidateViews() {
        return monthlyCandidateViews;
    }

    public void setMonthlyCandidateViews(int monthlyCandidateViews) {
        this.monthlyCandidateViews = monthlyCandidateViews;
    }
}
