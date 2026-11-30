package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b3\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003J\t\u0010?\u001a\u00020\u0011HÆ\u0003J\t\u0010@\u001a\u00020\u0011HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u008d\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001J\u0013\u0010C\u001a\u00020\u00112\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020\u0005HÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\u0012\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u0010\u0019¨\u0006H"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawMagicPrizeDetail;", "Ljava/io/Serializable;", "entitlementType", "", "myPlanOrderNumber", "", "reason", "usesAllowed", "myPlanStatus", "startDateTime", "endDateTime", "partyGuests", "", "Lcom/disney/wdpro/smed_ui/service/model/PartyGuest;", "experiences", "Lcom/disney/wdpro/smed_ui/service/model/Experience;", "paEntitlement", "", "paBundleEntitlement", "ticketName", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;)V", "getEntitlementType", "()Ljava/lang/String;", "setEntitlementType", "(Ljava/lang/String;)V", "getMyPlanOrderNumber", "()I", "setMyPlanOrderNumber", "(I)V", "getReason", "setReason", "getUsesAllowed", "setUsesAllowed", "getMyPlanStatus", "setMyPlanStatus", "getStartDateTime", "setStartDateTime", "getEndDateTime", "setEndDateTime", "getPartyGuests", "()Ljava/util/List;", "setPartyGuests", "(Ljava/util/List;)V", "getExperiences", "setExperiences", "getPaEntitlement", "()Z", "setPaEntitlement", "(Z)V", "getPaBundleEntitlement", "setPaBundleEntitlement", "getTicketName", "setTicketName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LuckyDrawMagicPrizeDetail implements Serializable {
    private String endDateTime;
    private String entitlementType;
    private List<Experience> experiences;
    private int myPlanOrderNumber;
    private String myPlanStatus;
    private boolean paBundleEntitlement;
    private boolean paEntitlement;
    private List<PartyGuest> partyGuests;
    private String reason;
    private String startDateTime;
    private String ticketName;
    private int usesAllowed;

    public LuckyDrawMagicPrizeDetail(String entitlementType, int i, String reason, int i2, String myPlanStatus, String startDateTime, String endDateTime, List<PartyGuest> partyGuests, List<Experience> experiences, boolean z, boolean z2, String ticketName) {
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(myPlanStatus, "myPlanStatus");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        Intrinsics.checkNotNullParameter(partyGuests, "partyGuests");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        Intrinsics.checkNotNullParameter(ticketName, "ticketName");
        this.entitlementType = entitlementType;
        this.myPlanOrderNumber = i;
        this.reason = reason;
        this.usesAllowed = i2;
        this.myPlanStatus = myPlanStatus;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.partyGuests = partyGuests;
        this.experiences = experiences;
        this.paEntitlement = z;
        this.paBundleEntitlement = z2;
        this.ticketName = ticketName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LuckyDrawMagicPrizeDetail copy$default(LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail, String str, int i, String str2, int i2, String str3, String str4, String str5, List list, List list2, boolean z, boolean z2, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = luckyDrawMagicPrizeDetail.entitlementType;
        }
        if ((i3 & 2) != 0) {
            i = luckyDrawMagicPrizeDetail.myPlanOrderNumber;
        }
        if ((i3 & 4) != 0) {
            str2 = luckyDrawMagicPrizeDetail.reason;
        }
        if ((i3 & 8) != 0) {
            i2 = luckyDrawMagicPrizeDetail.usesAllowed;
        }
        if ((i3 & 16) != 0) {
            str3 = luckyDrawMagicPrizeDetail.myPlanStatus;
        }
        if ((i3 & 32) != 0) {
            str4 = luckyDrawMagicPrizeDetail.startDateTime;
        }
        if ((i3 & 64) != 0) {
            str5 = luckyDrawMagicPrizeDetail.endDateTime;
        }
        if ((i3 & 128) != 0) {
            list = luckyDrawMagicPrizeDetail.partyGuests;
        }
        if ((i3 & 256) != 0) {
            list2 = luckyDrawMagicPrizeDetail.experiences;
        }
        if ((i3 & 512) != 0) {
            z = luckyDrawMagicPrizeDetail.paEntitlement;
        }
        if ((i3 & 1024) != 0) {
            z2 = luckyDrawMagicPrizeDetail.paBundleEntitlement;
        }
        if ((i3 & 2048) != 0) {
            str6 = luckyDrawMagicPrizeDetail.ticketName;
        }
        boolean z3 = z2;
        String str7 = str6;
        List list3 = list2;
        boolean z4 = z;
        String str8 = str5;
        List list4 = list;
        String str9 = str3;
        String str10 = str4;
        return luckyDrawMagicPrizeDetail.copy(str, i, str2, i2, str9, str10, str8, list4, list3, z4, z3, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntitlementType() {
        return this.entitlementType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getPaEntitlement() {
        return this.paEntitlement;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getPaBundleEntitlement() {
        return this.paBundleEntitlement;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTicketName() {
        return this.ticketName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMyPlanOrderNumber() {
        return this.myPlanOrderNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getUsesAllowed() {
        return this.usesAllowed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMyPlanStatus() {
        return this.myPlanStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    public final List<PartyGuest> component8() {
        return this.partyGuests;
    }

    public final List<Experience> component9() {
        return this.experiences;
    }

    public final LuckyDrawMagicPrizeDetail copy(String entitlementType, int myPlanOrderNumber, String reason, int usesAllowed, String myPlanStatus, String startDateTime, String endDateTime, List<PartyGuest> partyGuests, List<Experience> experiences, boolean paEntitlement, boolean paBundleEntitlement, String ticketName) {
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(myPlanStatus, "myPlanStatus");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        Intrinsics.checkNotNullParameter(partyGuests, "partyGuests");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        Intrinsics.checkNotNullParameter(ticketName, "ticketName");
        return new LuckyDrawMagicPrizeDetail(entitlementType, myPlanOrderNumber, reason, usesAllowed, myPlanStatus, startDateTime, endDateTime, partyGuests, experiences, paEntitlement, paBundleEntitlement, ticketName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LuckyDrawMagicPrizeDetail)) {
            return false;
        }
        LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail = (LuckyDrawMagicPrizeDetail) other;
        return Intrinsics.areEqual(this.entitlementType, luckyDrawMagicPrizeDetail.entitlementType) && this.myPlanOrderNumber == luckyDrawMagicPrizeDetail.myPlanOrderNumber && Intrinsics.areEqual(this.reason, luckyDrawMagicPrizeDetail.reason) && this.usesAllowed == luckyDrawMagicPrizeDetail.usesAllowed && Intrinsics.areEqual(this.myPlanStatus, luckyDrawMagicPrizeDetail.myPlanStatus) && Intrinsics.areEqual(this.startDateTime, luckyDrawMagicPrizeDetail.startDateTime) && Intrinsics.areEqual(this.endDateTime, luckyDrawMagicPrizeDetail.endDateTime) && Intrinsics.areEqual(this.partyGuests, luckyDrawMagicPrizeDetail.partyGuests) && Intrinsics.areEqual(this.experiences, luckyDrawMagicPrizeDetail.experiences) && this.paEntitlement == luckyDrawMagicPrizeDetail.paEntitlement && this.paBundleEntitlement == luckyDrawMagicPrizeDetail.paBundleEntitlement && Intrinsics.areEqual(this.ticketName, luckyDrawMagicPrizeDetail.ticketName);
    }

    public final String getEndDateTime() {
        return this.endDateTime;
    }

    public final String getEntitlementType() {
        return this.entitlementType;
    }

    public final List<Experience> getExperiences() {
        return this.experiences;
    }

    public final int getMyPlanOrderNumber() {
        return this.myPlanOrderNumber;
    }

    public final String getMyPlanStatus() {
        return this.myPlanStatus;
    }

    public final boolean getPaBundleEntitlement() {
        return this.paBundleEntitlement;
    }

    public final boolean getPaEntitlement() {
        return this.paEntitlement;
    }

    public final List<PartyGuest> getPartyGuests() {
        return this.partyGuests;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public final String getTicketName() {
        return this.ticketName;
    }

    public final int getUsesAllowed() {
        return this.usesAllowed;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.entitlementType.hashCode() * 31) + Integer.hashCode(this.myPlanOrderNumber)) * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.usesAllowed)) * 31) + this.myPlanStatus.hashCode()) * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode()) * 31) + this.partyGuests.hashCode()) * 31) + this.experiences.hashCode()) * 31) + Boolean.hashCode(this.paEntitlement)) * 31) + Boolean.hashCode(this.paBundleEntitlement)) * 31) + this.ticketName.hashCode();
    }

    public final void setEndDateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endDateTime = str;
    }

    public final void setEntitlementType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entitlementType = str;
    }

    public final void setExperiences(List<Experience> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.experiences = list;
    }

    public final void setMyPlanOrderNumber(int i) {
        this.myPlanOrderNumber = i;
    }

    public final void setMyPlanStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanStatus = str;
    }

    public final void setPaBundleEntitlement(boolean z) {
        this.paBundleEntitlement = z;
    }

    public final void setPaEntitlement(boolean z) {
        this.paEntitlement = z;
    }

    public final void setPartyGuests(List<PartyGuest> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.partyGuests = list;
    }

    public final void setReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reason = str;
    }

    public final void setStartDateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startDateTime = str;
    }

    public final void setTicketName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ticketName = str;
    }

    public final void setUsesAllowed(int i) {
        this.usesAllowed = i;
    }

    public String toString() {
        return "LuckyDrawMagicPrizeDetail(entitlementType=" + this.entitlementType + ", myPlanOrderNumber=" + this.myPlanOrderNumber + ", reason=" + this.reason + ", usesAllowed=" + this.usesAllowed + ", myPlanStatus=" + this.myPlanStatus + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", partyGuests=" + this.partyGuests + ", experiences=" + this.experiences + ", paEntitlement=" + this.paEntitlement + ", paBundleEntitlement=" + this.paBundleEntitlement + ", ticketName=" + this.ticketName + ")";
    }
}
