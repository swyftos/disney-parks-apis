package com.disney.wdpro.fastpassui.business.model;

import com.disney.wdpro.fastpassui.model.BaseModel;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class StandardPartyResponse extends BaseModel {
    private static final long serialVersionUID = 1;

    @SerializedName("isBonus")
    private final boolean bonus;
    private final String facility;
    private final String facilityType;
    private final String locationId;
    private final String locationType;
    private final String operationalDate;
    private final String parkId;
    private final List<PartyGuestResponse> partyGuests;

    @SerializedName("showEndTime")
    private final Date showEndTime;

    @SerializedName("showStartTime")
    private final Date showStartTime;

    @SerializedName("showtime")
    private final Date showTime;

    public StandardPartyResponse(Date date, Date date2, Date date3, String str, String str2, String str3, String str4, String str5, String str6, List<PartyGuestResponse> list, boolean z, Date date4, Date date5) {
        super(date, date2);
        this.showTime = date3 != null ? new Date(date3.getTime()) : null;
        this.showStartTime = date4 != null ? new Date(date4.getTime()) : null;
        this.showEndTime = date5 != null ? new Date(date5.getTime()) : null;
        this.operationalDate = str;
        this.facility = str2;
        this.facilityType = str3;
        this.locationId = str4;
        this.locationType = str5;
        this.parkId = str6;
        this.partyGuests = list;
        this.bonus = z;
    }

    public String getFacility() {
        return this.facility;
    }

    public String getFacilityType() {
        return this.facilityType;
    }

    public String getLocationId() {
        return this.locationId;
    }

    public String getLocationType() {
        return this.locationType;
    }

    public String getOperationalDate() {
        return this.operationalDate;
    }

    public String getParkId() {
        return this.parkId;
    }

    public List<PartyGuestResponse> getPartyGuests() {
        return this.partyGuests;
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

    public Date getShowTime() {
        if (this.showTime != null) {
            return new Date(this.showTime.getTime());
        }
        return null;
    }

    public boolean isBonus() {
        return this.bonus;
    }
}
