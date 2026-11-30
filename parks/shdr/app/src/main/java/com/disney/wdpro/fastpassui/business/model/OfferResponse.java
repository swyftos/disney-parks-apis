package com.disney.wdpro.fastpassui.business.model;

import com.disney.wdpro.fastpassui.model.BaseModel;
import com.disney.wdpro.fastpassui.model.GuestConflicts;
import com.disney.wdpro.fastpassui.model.ImpactedScheduleItem;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OfferResponse extends BaseModel {
    private static final long serialVersionUID = 1;
    private final String facilityId;
    private final String facilityType;
    private final List<GuestConflicts> guestConflicts;
    private final List<ImpactedScheduleItem> impactedScheduleItems;
    private final String locationId;
    private final String locationType;
    private Date showEndTime;
    private Date showStartTime;

    public OfferResponse(String str, String str2, String str3, String str4, Date date, Date date2, Date date3, Date date4, List<GuestConflicts> list, List<ImpactedScheduleItem> list2) {
        super(date, date2);
        this.facilityId = str;
        this.facilityType = str2;
        this.locationId = str3;
        this.locationType = str4;
        if (date3 != null) {
            this.showStartTime = new Date(date3.getTime());
        }
        if (date4 != null) {
            this.showEndTime = new Date(date4.getTime());
        }
        this.guestConflicts = list;
        this.impactedScheduleItems = list2;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getFacilityType() {
        return this.facilityType;
    }

    public List<GuestConflicts> getGuestConflicts() {
        return this.guestConflicts;
    }

    public List<ImpactedScheduleItem> getImpactedScheduleItems() {
        return this.impactedScheduleItems;
    }

    public String getLocationId() {
        return this.locationId;
    }

    public String getLocationType() {
        return this.locationType;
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
}
