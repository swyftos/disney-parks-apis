package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class DineSeatingPreference extends Content implements Serializable {

    @SerializedName("isDiningWaitlist")
    private boolean isDiningWaitlist;

    @SerializedName("modifiable")
    private boolean modifiable;

    @SerializedName("seating")
    private String seating;

    public boolean isDiningWaitlist() {
        return this.isDiningWaitlist;
    }

    public void setDiningWaitlist(boolean diningWaitlist) {
        this.isDiningWaitlist = diningWaitlist;
    }

    @Override // com.go.disney.disneycruise.athome.model.reservation.Content
    public ContentCardDetail getDashboardCard() {
        return super.getDashboardCard();
    }

    @Override // com.go.disney.disneycruise.athome.model.reservation.Content
    public void setDashboardCard(ContentCardDetail dashboardCard) {
        super.setDashboardCard(dashboardCard);
    }

    @Override // com.go.disney.disneycruise.athome.model.reservation.Content
    public ContentCardDetail getAcknowledgedCard() {
        return super.getAcknowledgedCard();
    }

    @Override // com.go.disney.disneycruise.athome.model.reservation.Content
    public void setAcknowledgedCard(ContentCardDetail acknowledgedCard) {
        super.setAcknowledgedCard(acknowledgedCard);
    }

    public void setModifiable(boolean modifiable) {
        this.modifiable = modifiable;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public void setSeating(String seating) {
        this.seating = seating;
    }

    public String getSeating() {
        return this.seating;
    }
}
