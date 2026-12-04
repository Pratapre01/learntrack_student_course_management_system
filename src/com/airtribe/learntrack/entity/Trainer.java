package com.airtribe.learntrack.entity;

public class Trainer extends Person {
    private String specialization;
    private boolean active;

    public Trainer() {
        super();
        this.active = true;
    }

    public Trainer(int id, String firstName, String lastName, String email, String specialization) {
        super(id, firstName, lastName, email);
        this.specialization = specialization;
        this.active = true;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return "Trainer: " + super.getDisplayName() +
               (specialization != null ? " (" + specialization + ")" : "");
    }

    @Override
    public String toString() {
        return "Trainer{id=" + getId() +
               ", name='" + getDisplayName() +
               "', email='" + getEmail() +
               "', specialization='" + specialization +
               "', active=" + active + "}";
    }
}
