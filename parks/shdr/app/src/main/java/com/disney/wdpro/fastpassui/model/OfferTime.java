package com.disney.wdpro.fastpassui.model;

import com.google.gson.annotations.SerializedName;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OfferTime extends BaseModel {
    private static final long serialVersionUID = 1;
    private final List<GuestConflicts> guestConflicts;
    private final List<ImpactedScheduleItem> impactedScheduleItems;
    private final String locationDbId;
    private final boolean locked;

    @SerializedName("id")
    private final String offerTimeId;
    private Date showEndTime;
    private Date showStartTime;

    public OfferTime(String str, Date date, Date date2, Date date3, Date date4, boolean z, List<GuestConflicts> list, List<ImpactedScheduleItem> list2, String str2) {
        super(date, date2);
        this.offerTimeId = str;
        this.locked = z;
        if (date3 != null) {
            this.showStartTime = new Date(date3.getTime());
        }
        if (date4 != null) {
            this.showEndTime = new Date(date4.getTime());
        }
        this.guestConflicts = list;
        this.impactedScheduleItems = list2;
        this.locationDbId = str2;
    }

    public List<GuestConflicts> getGuestConflicts() {
        return this.guestConflicts;
    }

    public String getId() {
        return this.offerTimeId;
    }

    public List<ImpactedScheduleItem> getImpactedScheduleItems() {
        return this.impactedScheduleItems;
    }

    public String getLocationDbId() {
        return this.locationDbId;
    }

    public Date getShowEndTime() {
        if (this.showEndTime != null) {
            return new Date(this.showEndTime.getTime());
        }
        return null;
    }

    public Date getShowStartTime() {
        if (this.showStartTime != null) {
            return new Date(this.showStartTime.getTime());
        }
        return null;
    }

    public boolean isLocked() {
        return this.locked;
    }
}
