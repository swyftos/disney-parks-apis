package com.disney.wdpro.ticketsandpasses.service.model.tms;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class GuestShareResponseContext implements Serializable {

    @SerializedName("guest_type")
    private p<GuestShareRequestContext.GuestType> guestType;
    private String profileId;

    public p<GuestShareRequestContext.GuestType> getGuestType() {
        return this.guestType;
    }

    public String getProfileId() {
        return this.profileId;
    }
}
