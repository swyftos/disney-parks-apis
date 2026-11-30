package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanChangeDateData;", "Ljava/io/Serializable;", "planId", "", "planDate", "name", "planDateText", "canChangeDate", "", "canDeletePlan", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getPlanId", "()Ljava/lang/String;", "getPlanDate", "getName", "getPlanDateText", "getCanChangeDate", "()Z", "getCanDeletePlan", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanChangeDateData implements Serializable {
    private final boolean canChangeDate;
    private final boolean canDeletePlan;
    private final String name;
    private final String planDate;
    private final String planDateText;
    private final String planId;

    public MyPlanChangeDateData(String planId, String planDate, String name, String planDateText, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(planDateText, "planDateText");
        this.planId = planId;
        this.planDate = planDate;
        this.name = name;
        this.planDateText = planDateText;
        this.canChangeDate = z;
        this.canDeletePlan = z2;
    }

    public static /* synthetic */ MyPlanChangeDateData copy$default(MyPlanChangeDateData myPlanChangeDateData, String str, String str2, String str3, String str4, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanChangeDateData.planId;
        }
        if ((i & 2) != 0) {
            str2 = myPlanChangeDateData.planDate;
        }
        if ((i & 4) != 0) {
            str3 = myPlanChangeDateData.name;
        }
        if ((i & 8) != 0) {
            str4 = myPlanChangeDateData.planDateText;
        }
        if ((i & 16) != 0) {
            z = myPlanChangeDateData.canChangeDate;
        }
        if ((i & 32) != 0) {
            z2 = myPlanChangeDateData.canDeletePlan;
        }
        boolean z3 = z;
        boolean z4 = z2;
        return myPlanChangeDateData.copy(str, str2, str3, str4, z3, z4);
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
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlanDateText() {
        return this.planDateText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCanChangeDate() {
        return this.canChangeDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCanDeletePlan() {
        return this.canDeletePlan;
    }

    public final MyPlanChangeDateData copy(String planId, String planDate, String name, String planDateText, boolean canChangeDate, boolean canDeletePlan) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(planDateText, "planDateText");
        return new MyPlanChangeDateData(planId, planDate, name, planDateText, canChangeDate, canDeletePlan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanChangeDateData)) {
            return false;
        }
        MyPlanChangeDateData myPlanChangeDateData = (MyPlanChangeDateData) other;
        return Intrinsics.areEqual(this.planId, myPlanChangeDateData.planId) && Intrinsics.areEqual(this.planDate, myPlanChangeDateData.planDate) && Intrinsics.areEqual(this.name, myPlanChangeDateData.name) && Intrinsics.areEqual(this.planDateText, myPlanChangeDateData.planDateText) && this.canChangeDate == myPlanChangeDateData.canChangeDate && this.canDeletePlan == myPlanChangeDateData.canDeletePlan;
    }

    public final boolean getCanChangeDate() {
        return this.canChangeDate;
    }

    public final boolean getCanDeletePlan() {
        return this.canDeletePlan;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlanDate() {
        return this.planDate;
    }

    public final String getPlanDateText() {
        return this.planDateText;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public int hashCode() {
        return (((((((((this.planId.hashCode() * 31) + this.planDate.hashCode()) * 31) + this.name.hashCode()) * 31) + this.planDateText.hashCode()) * 31) + Boolean.hashCode(this.canChangeDate)) * 31) + Boolean.hashCode(this.canDeletePlan);
    }

    public String toString() {
        return "MyPlanChangeDateData(planId=" + this.planId + ", planDate=" + this.planDate + ", name=" + this.name + ", planDateText=" + this.planDateText + ", canChangeDate=" + this.canChangeDate + ", canDeletePlan=" + this.canDeletePlan + ")";
    }
}
