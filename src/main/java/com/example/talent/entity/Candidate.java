package com.example.talent.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    private String headline;

    private String  githubUrl;

    @OneToMany(mappedBy = "candidate",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SkillRating> skillRatings = new ArrayList<>();

    public Candidate(){}

    public Candidate(User user, String headline, String githubUrl, List<SkillRating> skillRatings) {
        setUser(user);
        this.headline = headline;
        this.githubUrl = githubUrl;
        if (skillRatings != null) {
            for (SkillRating rating : skillRatings) {
                addSkillRating(rating);
            }
        }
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


    public void addSkillRating(SkillRating rating) {
        skillRatings.add(rating);
        rating.setCandidate(this);
    }

    public void removeSkillRating(SkillRating rating) {
        skillRatings.remove(rating);
        rating.setCandidate(null);
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Candidate candidate = (Candidate) o;
        return id != null && id.equals(candidate.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Candidate{" +
                "id=" + id +
                ", headline='" + headline + '\'' +
                ", githubUrl='" + githubUrl + '\'' +
                '}';
    }
}
