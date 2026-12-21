package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Itinerary implements Serializable {

    @SerializedName("days")
    private Day[] days;

    @SerializedName("links")
    private Link links;

    public void setDays(Day[] days) {
        this.days = days;
    }

    public Day[] getDays() {
        return this.days;
    }

    public void setLinks(Link links) {
        this.links = links;
    }

    public Link getLinks() {
        return this.links;
    }
}
