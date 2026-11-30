package com.disney.wdpro.fastpassui.business.model;

import com.disney.wdpro.fastpassui.model.EntitlementStatus;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PartyGuestResponse implements Serializable {
    private static final long serialVersionUID = 1;
    private final boolean canCancel;
    private final boolean canModify;
    private final String entitlementId;
    private final String guestId;
    private final EntitlementStatus status;

    public PartyGuestResponse(String str, String str2, EntitlementStatus entitlementStatus, boolean z, boolean z2) {
        this.guestId = str;
        this.entitlementId = str2;
        this.status = entitlementStatus;
        this.canModify = z;
        this.canCancel = z2;
    }

    public String getEntitlementId() {
        return this.entitlementId;
    }

    public String getGuestId() {
        return this.guestId;
    }

    public EntitlementStatus getStatus() {
        return this.status;
    }

    public boolean isCanCancel() {
        return this.canCancel;
    }

    public boolean isCanModify() {
        return this.canModify;
    }
}
