package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J?\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006("}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/PartyMemberBean;", "Ljava/io/Serializable;", "id", "", "assignedGuest", "Lcom/disney/wdpro/smed_ui/service/model/GuestName;", "name", "annualPass", "", "ticketType", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/smed_ui/service/model/GuestName;Ljava/lang/String;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getAssignedGuest", "()Lcom/disney/wdpro/smed_ui/service/model/GuestName;", "setAssignedGuest", "(Lcom/disney/wdpro/smed_ui/service/model/GuestName;)V", "getName", "setName", "getAnnualPass", "()Z", "setAnnualPass", "(Z)V", "getTicketType", "setTicketType", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PartyMemberBean implements Serializable {
    private boolean annualPass;
    private GuestName assignedGuest;
    private String id;
    private String name;
    private String ticketType;

    public PartyMemberBean(String id, GuestName guestName, String str, boolean z, String ticketType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ticketType, "ticketType");
        this.id = id;
        this.assignedGuest = guestName;
        this.name = str;
        this.annualPass = z;
        this.ticketType = ticketType;
    }

    public static /* synthetic */ PartyMemberBean copy$default(PartyMemberBean partyMemberBean, String str, GuestName guestName, String str2, boolean z, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partyMemberBean.id;
        }
        if ((i & 2) != 0) {
            guestName = partyMemberBean.assignedGuest;
        }
        if ((i & 4) != 0) {
            str2 = partyMemberBean.name;
        }
        if ((i & 8) != 0) {
            z = partyMemberBean.annualPass;
        }
        if ((i & 16) != 0) {
            str3 = partyMemberBean.ticketType;
        }
        String str4 = str3;
        String str5 = str2;
        return partyMemberBean.copy(str, guestName, str5, z, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestName getAssignedGuest() {
        return this.assignedGuest;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAnnualPass() {
        return this.annualPass;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTicketType() {
        return this.ticketType;
    }

    public final PartyMemberBean copy(String id, GuestName assignedGuest, String name, boolean annualPass, String ticketType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ticketType, "ticketType");
        return new PartyMemberBean(id, assignedGuest, name, annualPass, ticketType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyMemberBean)) {
            return false;
        }
        PartyMemberBean partyMemberBean = (PartyMemberBean) other;
        return Intrinsics.areEqual(this.id, partyMemberBean.id) && Intrinsics.areEqual(this.assignedGuest, partyMemberBean.assignedGuest) && Intrinsics.areEqual(this.name, partyMemberBean.name) && this.annualPass == partyMemberBean.annualPass && Intrinsics.areEqual(this.ticketType, partyMemberBean.ticketType);
    }

    public final boolean getAnnualPass() {
        return this.annualPass;
    }

    public final GuestName getAssignedGuest() {
        return this.assignedGuest;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        GuestName guestName = this.assignedGuest;
        int iHashCode2 = (iHashCode + (guestName == null ? 0 : guestName.hashCode())) * 31;
        String str = this.name;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.annualPass)) * 31) + this.ticketType.hashCode();
    }

    public final void setAnnualPass(boolean z) {
        this.annualPass = z;
    }

    public final void setAssignedGuest(GuestName guestName) {
        this.assignedGuest = guestName;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setTicketType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ticketType = str;
    }

    public String toString() {
        return "PartyMemberBean(id=" + this.id + ", assignedGuest=" + this.assignedGuest + ", name=" + this.name + ", annualPass=" + this.annualPass + ", ticketType=" + this.ticketType + ")";
    }
}
