package com.disney.wdpro.dlr.fastpass_lib.common.model;

import com.disney.wdpro.fastpassui.model.BaseModel;
import com.disney.wdpro.fastpassui.model.EntitlementStatus;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassStandardPartyResponse extends BaseModel {
    private static final long serialVersionUID = 1;

    @SerializedName("isBonus")
    private final boolean bonus;
    private final String facility;
    private final String facilityType;
    private final String locationId;
    private final String locationType;
    private final String operationalDate;
    private final String parkId;
    private final List<DLRFastPassPartyGuestResponse> partyGuests;
    private final Date showEndTime;
    private final Date showStartTime;

    @SerializedName("showtime")
    private final Date showTime;

    public DLRFastPassStandardPartyResponse(Date date, Date date2, Date date3, Date date4, Date date5, String str, String str2, String str3, String str4, String str5, String str6, List<DLRFastPassPartyGuestResponse> list, boolean z, boolean z2) {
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
        this.status = getStatus();
    }

    public Predicate<DLRFastPassPartyGuestResponse> getCanRedeemPredicate() {
        return new Predicate<DLRFastPassPartyGuestResponse>() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassStandardPartyResponse.1
            @Override // com.google.common.base.Predicate
            public boolean apply(DLRFastPassPartyGuestResponse dLRFastPassPartyGuestResponse) {
                return dLRFastPassPartyGuestResponse.canRedeem;
            }
        };
    }

    public Predicate<DLRFastPassPartyGuestResponse> getDLRFastPassPartyGuestResponseCanUsePredicate() {
        return new Predicate<DLRFastPassPartyGuestResponse>() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassStandardPartyResponse.2
            @Override // com.google.common.base.Predicate
            public boolean apply(DLRFastPassPartyGuestResponse dLRFastPassPartyGuestResponse) {
                return dLRFastPassPartyGuestResponse.getStatus() == EntitlementStatus.BOOKED || dLRFastPassPartyGuestResponse.getStatus() == EntitlementStatus.IN_QUEUE;
            }
        };
    }

    public String getFacility() {
        return this.facility;
    }

    public String getFacilityType() {
        return this.facilityType;
    }

    public boolean getIsRedeemable() {
        return FluentIterable.from(this.partyGuests).anyMatch(getCanRedeemPredicate());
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

    public List<DLRFastPassPartyGuestResponse> getPartyGuests() {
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

    @Override // com.disney.wdpro.fastpassui.model.BaseModel
    public EntitlementStatus getStatus() {
        return FluentIterable.from(this.partyGuests).filter(getDLRFastPassPartyGuestResponseCanUsePredicate()).isEmpty() ? EntitlementStatus.EXPIRED : EntitlementStatus.BOOKED;
    }

    public boolean isBonus() {
        return this.bonus;
    }
}
