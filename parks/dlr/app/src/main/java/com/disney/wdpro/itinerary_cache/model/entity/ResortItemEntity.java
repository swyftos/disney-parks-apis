package com.disney.wdpro.itinerary_cache.model.entity;

import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.resort.OlciEligibility;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class ResortItemEntity {
    private SecurityStringWrapper confirmationNumber;
    private final SecurityStringWrapper itineraryId;
    private OlciEligibility olciEligibility;
    private SecurityStringWrapper reservationNumber;
    private String status;
    private SecurityStringWrapper travelPlanId;
    private boolean waterparkAccessEligible;

    public ResortItemEntity(SecurityStringWrapper securityStringWrapper) {
        this.itineraryId = securityStringWrapper;
    }

    public SecurityStringWrapper getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public SecurityStringWrapper getItineraryId() {
        return this.itineraryId;
    }

    public OlciEligibility getOlciEligibility() {
        return this.olciEligibility;
    }

    public SecurityStringWrapper getReservationNumber() {
        return this.reservationNumber;
    }

    public String getStatus() {
        return this.status;
    }

    public SecurityStringWrapper getTravelPlanId() {
        return this.travelPlanId;
    }

    public boolean isWaterparkAccessEligible() {
        return this.waterparkAccessEligible;
    }

    public void setConfirmationNumber(SecurityStringWrapper securityStringWrapper) {
        this.confirmationNumber = securityStringWrapper;
    }

    public void setOlciEligibility(OlciEligibility olciEligibility) {
        this.olciEligibility = olciEligibility;
    }

    public void setReservationNumber(SecurityStringWrapper securityStringWrapper) {
        this.reservationNumber = securityStringWrapper;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTravelPlanId(SecurityStringWrapper securityStringWrapper) {
        this.travelPlanId = securityStringWrapper;
    }

    public void setWaterparkAccessEligible(boolean z) {
        this.waterparkAccessEligible = z;
    }
}
