package com.disney.wdpro.myplanrevamp.model.body;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003Ji\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/body/MyPlanDetailRequestBody;", "", "planId", "", "planDate", "cardId", "entitlementType", "facilityId", FacialPassConstants.KEY_CONFIRMATION_ID, "ticketVid", "visualIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPlanId", "()Ljava/lang/String;", "setPlanId", "(Ljava/lang/String;)V", "getPlanDate", "setPlanDate", "getCardId", "setCardId", "getEntitlementType", "setEntitlementType", "getFacilityId", "setFacilityId", "getConfirmationNumber", "setConfirmationNumber", "getTicketVid", "setTicketVid", "getVisualIds", "()Ljava/util/List;", "setVisualIds", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanDetailRequestBody {
    private String cardId;
    private String confirmationNumber;
    private String entitlementType;
    private String facilityId;
    private String planDate;
    private String planId;
    private String ticketVid;
    private List<String> visualIds;

    public MyPlanDetailRequestBody(String planId, String planDate, String str, String entitlementType, String str2, String str3, String str4, List<String> list) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        this.planId = planId;
        this.planDate = planDate;
        this.cardId = str;
        this.entitlementType = entitlementType;
        this.facilityId = str2;
        this.confirmationNumber = str3;
        this.ticketVid = str4;
        this.visualIds = list;
    }

    public /* synthetic */ MyPlanDetailRequestBody(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyPlanDetailRequestBody copy$default(MyPlanDetailRequestBody myPlanDetailRequestBody, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanDetailRequestBody.planId;
        }
        if ((i & 2) != 0) {
            str2 = myPlanDetailRequestBody.planDate;
        }
        if ((i & 4) != 0) {
            str3 = myPlanDetailRequestBody.cardId;
        }
        if ((i & 8) != 0) {
            str4 = myPlanDetailRequestBody.entitlementType;
        }
        if ((i & 16) != 0) {
            str5 = myPlanDetailRequestBody.facilityId;
        }
        if ((i & 32) != 0) {
            str6 = myPlanDetailRequestBody.confirmationNumber;
        }
        if ((i & 64) != 0) {
            str7 = myPlanDetailRequestBody.ticketVid;
        }
        if ((i & 128) != 0) {
            list = myPlanDetailRequestBody.visualIds;
        }
        String str8 = str7;
        List list2 = list;
        String str9 = str5;
        String str10 = str6;
        return myPlanDetailRequestBody.copy(str, str2, str3, str4, str9, str10, str8, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlanDate() {
        return this.planDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEntitlementType() {
        return this.entitlementType;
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

    public final List<String> component8() {
        return this.visualIds;
    }

    public final MyPlanDetailRequestBody copy(String planId, String planDate, String cardId, String entitlementType, String facilityId, String confirmationNumber, String ticketVid, List<String> visualIds) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        return new MyPlanDetailRequestBody(planId, planDate, cardId, entitlementType, facilityId, confirmationNumber, ticketVid, visualIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanDetailRequestBody)) {
            return false;
        }
        MyPlanDetailRequestBody myPlanDetailRequestBody = (MyPlanDetailRequestBody) other;
        return Intrinsics.areEqual(this.planId, myPlanDetailRequestBody.planId) && Intrinsics.areEqual(this.planDate, myPlanDetailRequestBody.planDate) && Intrinsics.areEqual(this.cardId, myPlanDetailRequestBody.cardId) && Intrinsics.areEqual(this.entitlementType, myPlanDetailRequestBody.entitlementType) && Intrinsics.areEqual(this.facilityId, myPlanDetailRequestBody.facilityId) && Intrinsics.areEqual(this.confirmationNumber, myPlanDetailRequestBody.confirmationNumber) && Intrinsics.areEqual(this.ticketVid, myPlanDetailRequestBody.ticketVid) && Intrinsics.areEqual(this.visualIds, myPlanDetailRequestBody.visualIds);
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final String getEntitlementType() {
        return this.entitlementType;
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
        int iHashCode = ((this.planId.hashCode() * 31) + this.planDate.hashCode()) * 31;
        String str = this.cardId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.entitlementType.hashCode()) * 31;
        String str2 = this.facilityId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirmationNumber;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ticketVid;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.visualIds;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setConfirmationNumber(String str) {
        this.confirmationNumber = str;
    }

    public final void setEntitlementType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entitlementType = str;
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
        return "MyPlanDetailRequestBody(planId=" + this.planId + ", planDate=" + this.planDate + ", cardId=" + this.cardId + ", entitlementType=" + this.entitlementType + ", facilityId=" + this.facilityId + ", confirmationNumber=" + this.confirmationNumber + ", ticketVid=" + this.ticketVid + ", visualIds=" + this.visualIds + ")";
    }
}
