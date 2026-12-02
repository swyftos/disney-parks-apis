package com.disney.cruise.disneycruise.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class MyPlans {
    private final List<ItineraryItem> activities;
    private final List<ItineraryItem> diningRotations;
    private final List<ItineraryItem> signatureActivities;

    public List<ItineraryItem> getActivities() {
        return this.activities;
    }

    public List<ItineraryItem> getSignatureActivities() {
        return this.signatureActivities;
    }

    public List<ItineraryItem> getDiningRotations() {
        return this.diningRotations;
    }
}
