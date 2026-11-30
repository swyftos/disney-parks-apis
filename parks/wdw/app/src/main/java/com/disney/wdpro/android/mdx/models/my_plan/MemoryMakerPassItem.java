package com.disney.wdpro.android.mdx.models.my_plan;

import java.io.Serializable;

/* JADX INFO: loaded from: classes33.dex */
public class MemoryMakerPassItem extends ItineraryItem implements IMyReservationUI, Serializable {
    private String assignedGuestName;
    private String confirmationNumber;
    private String entitlementId;
    private String entitlementName;
    private boolean reassignable;
    private com.disney.wdpro.android.mdx.fragments.my_plans.a status;
    private String type;

    public String getAssignedGuestName() {
        return this.assignedGuestName;
    }

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public String getEntitlementId() {
        return this.entitlementId;
    }

    public String getEntitlementName() {
        return this.entitlementName;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public jl.a.a getItineraryType() {
        return jl.a.a.PERSONAL_MAGIC;
    }

    public com.disney.wdpro.android.mdx.fragments.my_plans.a getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.IMyReservationUI
    public boolean isHeader() {
        return false;
    }

    public boolean isReassignable() {
        return this.reassignable;
    }

    public void setAssignedGuestName(String str) {
        this.assignedGuestName = str;
    }

    public void setConfirmationNumber(String str) {
        this.confirmationNumber = str;
    }

    public void setEntitlementId(String str) {
        this.entitlementId = str;
    }

    public void setEntitlementName(String str) {
        this.entitlementName = str;
    }

    public void setReassignable(boolean z) {
        this.reassignable = z;
    }

    public void setStatus(com.disney.wdpro.android.mdx.fragments.my_plans.a aVar) {
        this.status = aVar;
    }

    public void setType(String str) {
        this.type = str;
    }
}
