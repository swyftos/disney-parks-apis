package com.disney.wdpro.photopass_plus.abtesting;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public enum ExperienceType {
    A_LA_CARTE("A La Carte"),
    CONTROL("control"),
    UNDEFINED("Undefined"),
    EXPERIENCE_A("ExperienceA"),
    EXPERIENCE_B("ExperienceB"),
    EXPERIENCE_C("ExperienceC");

    private String experienceCode;

    ExperienceType(String str) {
        this.experienceCode = str;
    }

    public String getExperience() {
        return this.experienceCode;
    }
}
