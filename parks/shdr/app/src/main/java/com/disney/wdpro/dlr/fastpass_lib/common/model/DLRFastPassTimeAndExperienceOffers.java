package com.disney.wdpro.dlr.fastpass_lib.common.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassTimeAndExperienceOffers {
    private final List<DLRFastPassExperienceGroup> experienceGroups;
    private final String requestId;
    private final List<DLRFastPassExperiencesOffers> unavailableExperiences;

    public DLRFastPassTimeAndExperienceOffers(String str, List<DLRFastPassExperienceGroup> list, List<DLRFastPassExperiencesOffers> list2) {
        this.requestId = str;
        this.experienceGroups = list;
        this.unavailableExperiences = list2;
    }

    public List<DLRFastPassExperienceGroup> getExperienceGroups() {
        return this.experienceGroups;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public List<DLRFastPassExperiencesOffers> getUnavailableExperiences() {
        return this.unavailableExperiences;
    }
}
