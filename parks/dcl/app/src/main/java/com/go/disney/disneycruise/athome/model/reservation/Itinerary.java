package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Itinerary implements Serializable {

    @SerializedName("days")
    private Day[] days;

    @SerializedName(OTUXParamsKeys.OT_UX_LINKS)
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
