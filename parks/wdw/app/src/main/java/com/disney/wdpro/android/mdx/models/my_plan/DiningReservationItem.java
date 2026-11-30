package com.disney.wdpro.android.mdx.models.my_plan;

import com.disney.wdpro.reservations_linking_ui.model.k;

/* JADX INFO: loaded from: classes33.dex */
public class DiningReservationItem extends ItineraryItem {
    private static final long serialVersionUID = 1;
    private String confirmationNumber;
    private String mealPeriod;
    private k partyMix;
    private String resortArea;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public jl.a.a getItineraryType() {
        return jl.a.a.DINING_ITINERARY_TYPE;
    }

    public String getMealPeriod() {
        return this.mealPeriod;
    }

    public k getPartyMix() {
        return this.partyMix;
    }

    public String getResortArea() {
        return this.resortArea;
    }

    public void setConfirmationNumber(String str) {
        this.confirmationNumber = str;
    }

    public void setMealPeriod(String str) {
        this.mealPeriod = str;
    }

    public void setPartyMix(k kVar) {
        this.partyMix = kVar;
    }

    public void setResortArea(String str) {
        this.resortArea = str;
    }
}
