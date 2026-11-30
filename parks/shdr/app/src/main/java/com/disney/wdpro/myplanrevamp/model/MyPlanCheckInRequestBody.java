package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanCheckInRequestBody;", "Ljava/io/Serializable;", "planId", "", "planVersion", "planDate", "cardId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlanId", "()Ljava/lang/String;", "getPlanVersion", "getPlanDate", "getCardId", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanCheckInRequestBody implements Serializable {
    private final String cardId;
    private final String planDate;
    private final String planId;
    private final String planVersion;

    public MyPlanCheckInRequestBody(String planId, String planVersion, String planDate, String cardId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planVersion, "planVersion");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        this.planId = planId;
        this.planVersion = planVersion;
        this.planDate = planDate;
        this.cardId = cardId;
    }

    public static /* synthetic */ MyPlanCheckInRequestBody copy$default(MyPlanCheckInRequestBody myPlanCheckInRequestBody, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanCheckInRequestBody.planId;
        }
        if ((i & 2) != 0) {
            str2 = myPlanCheckInRequestBody.planVersion;
        }
        if ((i & 4) != 0) {
            str3 = myPlanCheckInRequestBody.planDate;
        }
        if ((i & 8) != 0) {
            str4 = myPlanCheckInRequestBody.cardId;
        }
        return myPlanCheckInRequestBody.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlanVersion() {
        return this.planVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlanDate() {
        return this.planDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    public final MyPlanCheckInRequestBody copy(String planId, String planVersion, String planDate, String cardId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planVersion, "planVersion");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return new MyPlanCheckInRequestBody(planId, planVersion, planDate, cardId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanCheckInRequestBody)) {
            return false;
        }
        MyPlanCheckInRequestBody myPlanCheckInRequestBody = (MyPlanCheckInRequestBody) other;
        return Intrinsics.areEqual(this.planId, myPlanCheckInRequestBody.planId) && Intrinsics.areEqual(this.planVersion, myPlanCheckInRequestBody.planVersion) && Intrinsics.areEqual(this.planDate, myPlanCheckInRequestBody.planDate) && Intrinsics.areEqual(this.cardId, myPlanCheckInRequestBody.cardId);
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getPlanDate() {
        return this.planDate;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getPlanVersion() {
        return this.planVersion;
    }

    public int hashCode() {
        return (((((this.planId.hashCode() * 31) + this.planVersion.hashCode()) * 31) + this.planDate.hashCode()) * 31) + this.cardId.hashCode();
    }

    public String toString() {
        return "MyPlanCheckInRequestBody(planId=" + this.planId + ", planVersion=" + this.planVersion + ", planDate=" + this.planDate + ", cardId=" + this.cardId + ")";
    }
}
