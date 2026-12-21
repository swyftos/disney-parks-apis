package com.disney.cruise.disneycruise.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
