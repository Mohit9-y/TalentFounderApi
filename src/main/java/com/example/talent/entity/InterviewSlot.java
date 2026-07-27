package com.example.talent.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class InterviewSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "interviewer_id", nullable = false)
    private Interviewer interviewer;

    @ManyToOne
    @JoinColumn(name = "candidate_id")
    private Candidate bookedByCandidate;

    private LocalDateTime startTime;

    private boolean isBooked = false;

    public InterviewSlot() {}

    public InterviewSlot(Interviewer interviewer, Candidate bookedByCandidate, LocalDateTime startTime, boolean isBooked) {
        setInterviewer(interviewer);
        setBookedByCandidate(bookedByCandidate);
        this.startTime = startTime;
        this.isBooked = isBooked;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Interviewer getInterviewer() {
        return interviewer;
    }

    public void setInterviewer(Interviewer interviewer) {
        this.interviewer = interviewer;
    }

    public Candidate getBookedByCandidate() {
        return bookedByCandidate;
    }

    public void setBookedByCandidate(Candidate bookedByCandidate) {
        this.bookedByCandidate = bookedByCandidate;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}
