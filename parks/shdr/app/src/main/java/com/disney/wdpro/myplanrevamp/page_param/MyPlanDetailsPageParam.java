package com.disney.wdpro.myplanrevamp.page_param;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.myplanrevamp.model.EntitlementType;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rHÆ\u0003Ju\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rHÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00069"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanDetailsPageParam;", "Ljava/io/Serializable;", "entitlementType", "Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "planDate", "", "planId", "cardId", "facilityId", FacialPassConstants.KEY_CONFIRMATION_ID, "ticketVid", "entryPointTrack", "visualIds", "", "<init>", "(Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getEntitlementType", "()Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "setEntitlementType", "(Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;)V", "getPlanDate", "()Ljava/lang/String;", "setPlanDate", "(Ljava/lang/String;)V", "getPlanId", "setPlanId", "getCardId", "setCardId", "getFacilityId", "setFacilityId", "getConfirmationNumber", "setConfirmationNumber", "getTicketVid", "setTicketVid", "getEntryPointTrack", "setEntryPointTrack", "getVisualIds", "()Ljava/util/List;", "setVisualIds", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanDetailsPageParam implements Serializable {
    private String cardId;
    private String confirmationNumber;
    private EntitlementType entitlementType;
    private String entryPointTrack;
    private String facilityId;
    private String planDate;
    private String planId;
    private String ticketVid;
    private List<String> visualIds;

    public MyPlanDetailsPageParam(EntitlementType entitlementType, String planDate, String planId, String str, String str2, String str3, String str4, String str5, List<String> list) {
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(planId, "planId");
        this.entitlementType = entitlementType;
        this.planDate = planDate;
        this.planId = planId;
        this.cardId = str;
        this.facilityId = str2;
        this.confirmationNumber = str3;
        this.ticketVid = str4;
        this.entryPointTrack = str5;
        this.visualIds = list;
    }

    public /* synthetic */ MyPlanDetailsPageParam(EntitlementType entitlementType, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(entitlementType, str, str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyPlanDetailsPageParam copy$default(MyPlanDetailsPageParam myPlanDetailsPageParam, EntitlementType entitlementType, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            entitlementType = myPlanDetailsPageParam.entitlementType;
        }
        if ((i & 2) != 0) {
            str = myPlanDetailsPageParam.planDate;
        }
        if ((i & 4) != 0) {
            str2 = myPlanDetailsPageParam.planId;
        }
        if ((i & 8) != 0) {
            str3 = myPlanDetailsPageParam.cardId;
        }
        if ((i & 16) != 0) {
            str4 = myPlanDetailsPageParam.facilityId;
        }
        if ((i & 32) != 0) {
            str5 = myPlanDetailsPageParam.confirmationNumber;
        }
        if ((i & 64) != 0) {
            str6 = myPlanDetailsPageParam.ticketVid;
        }
        if ((i & 128) != 0) {
            str7 = myPlanDetailsPageParam.entryPointTrack;
        }
        if ((i & 256) != 0) {
            list = myPlanDetailsPageParam.visualIds;
        }
        String str8 = str7;
        List list2 = list;
        String str9 = str5;
        String str10 = str6;
        String str11 = str4;
        String str12 = str2;
        return myPlanDetailsPageParam.copy(entitlementType, str, str12, str3, str11, str9, str10, str8, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlanDate() {
        return this.planDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTicketVid() {
        return this.ticketVid;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEntryPointTrack() {
        return this.entryPointTrack;
    }

    public final List<String> component9() {
        return this.visualIds;
    }

    public final MyPlanDetailsPageParam copy(EntitlementType entitlementType, String planDate, String planId, String cardId, String facilityId, String confirmationNumber, String ticketVid, String entryPointTrack, List<String> visualIds) {
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(planId, "planId");
        return new MyPlanDetailsPageParam(entitlementType, planDate, planId, cardId, facilityId, confirmationNumber, ticketVid, entryPointTrack, visualIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanDetailsPageParam)) {
            return false;
        }
        MyPlanDetailsPageParam myPlanDetailsPageParam = (MyPlanDetailsPageParam) other;
        return this.entitlementType == myPlanDetailsPageParam.entitlementType && Intrinsics.areEqual(this.planDate, myPlanDetailsPageParam.planDate) && Intrinsics.areEqual(this.planId, myPlanDetailsPageParam.planId) && Intrinsics.areEqual(this.cardId, myPlanDetailsPageParam.cardId) && Intrinsics.areEqual(this.facilityId, myPlanDetailsPageParam.facilityId) && Intrinsics.areEqual(this.confirmationNumber, myPlanDetailsPageParam.confirmationNumber) && Intrinsics.areEqual(this.ticketVid, myPlanDetailsPageParam.ticketVid) && Intrinsics.areEqual(this.entryPointTrack, myPlanDetailsPageParam.entryPointTrack) && Intrinsics.areEqual(this.visualIds, myPlanDetailsPageParam.visualIds);
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    public final String getEntryPointTrack() {
        return this.entryPointTrack;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getPlanDate() {
        return this.planDate;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getTicketVid() {
        return this.ticketVid;
    }

    public final List<String> getVisualIds() {
        return this.visualIds;
    }

    public int hashCode() {
        int iHashCode = ((((this.entitlementType.hashCode() * 31) + this.planDate.hashCode()) * 31) + this.planId.hashCode()) * 31;
        String str = this.cardId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.facilityId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirmationNumber;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ticketVid;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.entryPointTrack;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.visualIds;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setConfirmationNumber(String str) {
        this.confirmationNumber = str;
    }

    public final void setEntitlementType(EntitlementType entitlementType) {
        Intrinsics.checkNotNullParameter(entitlementType, "<set-?>");
        this.entitlementType = entitlementType;
    }

    public final void setEntryPointTrack(String str) {
        this.entryPointTrack = str;
    }

    public final void setFacilityId(String str) {
        this.facilityId = str;
    }

    public final void setPlanDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planDate = str;
    }

    public final void setPlanId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planId = str;
    }

    public final void setTicketVid(String str) {
        this.ticketVid = str;
    }

    public final void setVisualIds(List<String> list) {
        this.visualIds = list;
    }

    public String toString() {
        return "MyPlanDetailsPageParam(entitlementType=" + this.entitlementType + ", planDate=" + this.planDate + ", planId=" + this.planId + ", cardId=" + this.cardId + ", facilityId=" + this.facilityId + ", confirmationNumber=" + this.confirmationNumber + ", ticketVid=" + this.ticketVid + ", entryPointTrack=" + this.entryPointTrack + ", visualIds=" + this.visualIds + ")";
    }
}
