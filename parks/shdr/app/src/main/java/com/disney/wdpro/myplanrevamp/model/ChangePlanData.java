package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012¨\u0006#"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/ChangePlanData;", "Ljava/io/Serializable;", "planId", "", "planDate", "name", "planDateText", "canChangeDate", "", "canDeletePlan", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getPlanId", "()Ljava/lang/String;", "getPlanDate", "getName", "getPlanDateText", "getCanChangeDate", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanDeletePlan", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/myplanrevamp/model/ChangePlanData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChangePlanData implements Serializable {
    private final Boolean canChangeDate;
    private final Boolean canDeletePlan;
    private final String name;
    private final String planDate;
    private final String planDateText;
    private final String planId;

    public ChangePlanData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ChangePlanData(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2) {
        this.planId = str;
        this.planDate = str2;
        this.name = str3;
        this.planDateText = str4;
        this.canChangeDate = bool;
        this.canDeletePlan = bool2;
    }

    public /* synthetic */ ChangePlanData(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? Boolean.FALSE : bool, (i & 32) != 0 ? Boolean.FALSE : bool2);
    }

    public static /* synthetic */ ChangePlanData copy$default(ChangePlanData changePlanData, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = changePlanData.planId;
        }
        if ((i & 2) != 0) {
            str2 = changePlanData.planDate;
        }
        if ((i & 4) != 0) {
            str3 = changePlanData.name;
        }
        if ((i & 8) != 0) {
            str4 = changePlanData.planDateText;
        }
        if ((i & 16) != 0) {
            bool = changePlanData.canChangeDate;
        }
        if ((i & 32) != 0) {
            bool2 = changePlanData.canDeletePlan;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return changePlanData.copy(str, str2, str3, str4, bool3, bool4);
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
    public final Boolean getCanChangeDate() {
        return this.canChangeDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getCanDeletePlan() {
        return this.canDeletePlan;
    }

    public final ChangePlanData copy(String planId, String planDate, String name, String planDateText, Boolean canChangeDate, Boolean canDeletePlan) {
        return new ChangePlanData(planId, planDate, name, planDateText, canChangeDate, canDeletePlan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangePlanData)) {
            return false;
        }
        ChangePlanData changePlanData = (ChangePlanData) other;
        return Intrinsics.areEqual(this.planId, changePlanData.planId) && Intrinsics.areEqual(this.planDate, changePlanData.planDate) && Intrinsics.areEqual(this.name, changePlanData.name) && Intrinsics.areEqual(this.planDateText, changePlanData.planDateText) && Intrinsics.areEqual(this.canChangeDate, changePlanData.canChangeDate) && Intrinsics.areEqual(this.canDeletePlan, changePlanData.canDeletePlan);
    }

    public final Boolean getCanChangeDate() {
        return this.canChangeDate;
    }

    public final Boolean getCanDeletePlan() {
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
        String str = this.planId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.planDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.planDateText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.canChangeDate;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canDeletePlan;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "ChangePlanData(planId=" + this.planId + ", planDate=" + this.planDate + ", name=" + this.name + ", planDateText=" + this.planDateText + ", canChangeDate=" + this.canChangeDate + ", canDeletePlan=" + this.canDeletePlan + ")";
    }
}
