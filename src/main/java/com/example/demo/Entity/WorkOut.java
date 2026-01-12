package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "workouts")
public class WorkOut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
    private Long id;

    private String type;
    private int duration;

    public WorkOut() {}
    public WorkOut(String type, int duration) {
        this.type = type;
        this.duration = duration;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
}
