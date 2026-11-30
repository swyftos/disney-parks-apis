package com.disney.wdpro.android.mdx.models.my_plan;

import com.disney.wdpro.reservations_linking_ui.model.k;
import com.google.common.collect.b0;
import com.google.common.collect.g2;

/* JADX INFO: loaded from: classes33.dex */
public class ResortReservationItem extends ItineraryItem {
    private static final int EQUALS_RESULT = 0;
    private static final long serialVersionUID = 1;
    private String confirmationNumber;
    private String facilityId;
    private k partyMix;
    private String reservationNumber;
    private String resortArea;
    private String resortCheckinTime;
    private String roomDescription;

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public String getFacilityId() {
        return this.facilityId;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public jl.a.a getItineraryType() {
        return jl.a.a.RESORT_ITINERARY_TYPE;
    }

    public k getPartyMix() {
        return this.partyMix;
    }

    public String getReservationNumber() {
        return this.reservationNumber;
    }

    public String getResortArea() {
        return this.resortArea;
    }

    public String getResortCheckinTime() {
        return this.resortCheckinTime;
    }

    public String getRoomDescription() {
        return this.roomDescription;
    }

    public void setConfirmationNumber(String str) {
        this.confirmationNumber = str;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public void setFacilityId(String str) {
        this.facilityId = str;
    }

    public void setPartyMix(k kVar) {
        this.partyMix = kVar;
    }

    public void setReservationNumber(String str) {
        this.reservationNumber = str;
    }

    public void setResortArea(String str) {
        this.resortArea = str;
    }

    public void setResortCheckinTime(String str) {
        this.resortCheckinTime = str;
    }

    public void setRoomDescription(String str) {
        this.roomDescription = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem, java.lang.Comparable
    public int compareTo(ItineraryItem itineraryItem) {
        int iCompareTo = super.compareTo(itineraryItem);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        ResortReservationItem resortReservationItem = (ResortReservationItem) itineraryItem;
        return b0.k().g(getRoomDescription(), resortReservationItem.getRoomDescription(), g2.usingToString().nullsLast()).g(getPartyMix(), resortReservationItem.getPartyMix(), g2.usingToString().nullsLast()).j();
    }
}
