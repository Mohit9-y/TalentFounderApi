package com.example.talent.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "recruiters")
public class Recruiter {
    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private User user;

    private String companyName;

    private String jobTitle;

    private String companyWebsite;

    private String linkedinUrl;

    private String workEmail;

    private String companyDescription;

    private int monthlyCandidateViews;

    public Recruiter(){}

    public Recruiter( User user, String companyName, String jobTitle, String companyWebsite, String linkedinUrl, String workEmail, String companyDescription, int monthlyCandidateViews) {

        this.user = user;
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.companyWebsite = companyWebsite;
        this.linkedinUrl = linkedinUrl;
        this.workEmail = workEmail;
        this.companyDescription = companyDescription;
        this.monthlyCandidateViews = monthlyCandidateViews;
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
