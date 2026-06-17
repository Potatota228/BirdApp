package com.example.birdapp.model;

import java.util.List;

public class Bird {
    private String id;
    private String nameRu;
    private String nameLatin;
    private String description;
    private String behavior;
    private String humanRelation;
    private String interestingFacts;
    private List<BirdPhoto> photos;
    private String soundFile;
    private String habitat;
    private String season;

    public Bird() {}

    public String getId() { return id; }
    public String getNameRu() { return nameRu; }
    public String getNameLatin() { return nameLatin; }
    public String getDescription() { return description; }
    public String getBehavior() { return behavior; }
    public String getHumanRelation() { return humanRelation; }
    public String getInterestingFacts() { return interestingFacts; }
    public List<BirdPhoto> getPhotos() { return photos; }
    public String getSoundFile() { return soundFile; }
    public String getHabitat() { return habitat; }
    public String getSeason() { return season; }
}