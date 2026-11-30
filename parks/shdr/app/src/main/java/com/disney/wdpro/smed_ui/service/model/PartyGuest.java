package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003JE\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006+"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/PartyGuest;", "Ljava/io/Serializable;", "guestId", "", "entitlementId", "status", "usesRemaining", "", "canRedeem", "", "ticketName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "setGuestId", "(Ljava/lang/String;)V", "getEntitlementId", "setEntitlementId", "getStatus", "setStatus", "getUsesRemaining", "()I", "setUsesRemaining", "(I)V", "getCanRedeem", "()Z", "setCanRedeem", "(Z)V", "getTicketName", "setTicketName", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PartyGuest implements Serializable {
    private boolean canRedeem;
    private String entitlementId;
    private String guestId;
    private String status;
    private String ticketName;
    private int usesRemaining;

    public PartyGuest(String guestId, String entitlementId, String status, int i, boolean z, String ticketName) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(ticketName, "ticketName");
        this.guestId = guestId;
        this.entitlementId = entitlementId;
        this.status = status;
        this.usesRemaining = i;
        this.canRedeem = z;
        this.ticketName = ticketName;
    }

    public static /* synthetic */ PartyGuest copy$default(PartyGuest partyGuest, String str, String str2, String str3, int i, boolean z, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = partyGuest.guestId;
        }
        if ((i2 & 2) != 0) {
            str2 = partyGuest.entitlementId;
        }
        if ((i2 & 4) != 0) {
            str3 = partyGuest.status;
        }
        if ((i2 & 8) != 0) {
            i = partyGuest.usesRemaining;
        }
        if ((i2 & 16) != 0) {
            z = partyGuest.canRedeem;
        }
        if ((i2 & 32) != 0) {
            str4 = partyGuest.ticketName;
        }
        boolean z2 = z;
        String str5 = str4;
        return partyGuest.copy(str, str2, str3, i, z2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getUsesRemaining() {
        return this.usesRemaining;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCanRedeem() {
        return this.canRedeem;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTicketName() {
        return this.ticketName;
    }

    public final PartyGuest copy(String guestId, String entitlementId, String status, int usesRemaining, boolean canRedeem, String ticketName) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(ticketName, "ticketName");
        return new PartyGuest(guestId, entitlementId, status, usesRemaining, canRedeem, ticketName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyGuest)) {
            return false;
        }
        PartyGuest partyGuest = (PartyGuest) other;
        return Intrinsics.areEqual(this.guestId, partyGuest.guestId) && Intrinsics.areEqual(this.entitlementId, partyGuest.entitlementId) && Intrinsics.areEqual(this.status, partyGuest.status) && this.usesRemaining == partyGuest.usesRemaining && this.canRedeem == partyGuest.canRedeem && Intrinsics.areEqual(this.ticketName, partyGuest.ticketName);
    }

    public final boolean getCanRedeem() {
        return this.canRedeem;
    }

    public final String getEntitlementId() {
        return this.entitlementId;
    }

    public final String getGuestId() {
        return this.guestId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTicketName() {
        return this.ticketName;
    }

    public final int getUsesRemaining() {
        return this.usesRemaining;
    }

    public int hashCode() {
        return (((((((((this.guestId.hashCode() * 31) + this.entitlementId.hashCode()) * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.usesRemaining)) * 31) + Boolean.hashCode(this.canRedeem)) * 31) + this.ticketName.hashCode();
    }

    public final void setCanRedeem(boolean z) {
        this.canRedeem = z;
    }

    public final void setEntitlementId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entitlementId = str;
    }

    public final void setGuestId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestId = str;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final void setTicketName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ticketName = str;
    }

    public final void setUsesRemaining(int i) {
        this.usesRemaining = i;
    }

    public String toString() {
        return "PartyGuest(guestId=" + this.guestId + ", entitlementId=" + this.entitlementId + ", status=" + this.status + ", usesRemaining=" + this.usesRemaining + ", canRedeem=" + this.canRedeem + ", ticketName=" + this.ticketName + ")";
    }
}
