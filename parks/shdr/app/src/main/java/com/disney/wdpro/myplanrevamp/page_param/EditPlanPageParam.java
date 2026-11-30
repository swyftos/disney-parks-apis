package com.disney.wdpro.myplanrevamp.page_param;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017JV\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/page_param/EditPlanPageParam;", "Ljava/io/Serializable;", "planId", "", "planDate", "planDateText", "planName", "canDeletePlan", "", "canChangeDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getPlanId", "()Ljava/lang/String;", "setPlanId", "(Ljava/lang/String;)V", "getPlanDate", "setPlanDate", "getPlanDateText", "setPlanDateText", "getPlanName", "setPlanName", "getCanDeletePlan", "()Ljava/lang/Boolean;", "setCanDeletePlan", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCanChangeDate", "setCanChangeDate", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/myplanrevamp/page_param/EditPlanPageParam;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EditPlanPageParam implements Serializable {
    private Boolean canChangeDate;
    private Boolean canDeletePlan;
    private String planDate;
    private String planDateText;
    private String planId;
    private String planName;

    public EditPlanPageParam(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2) {
        this.planId = str;
        this.planDate = str2;
        this.planDateText = str3;
        this.planName = str4;
        this.canDeletePlan = bool;
        this.canChangeDate = bool2;
    }

    public static /* synthetic */ EditPlanPageParam copy$default(EditPlanPageParam editPlanPageParam, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = editPlanPageParam.planId;
        }
        if ((i & 2) != 0) {
            str2 = editPlanPageParam.planDate;
        }
        if ((i & 4) != 0) {
            str3 = editPlanPageParam.planDateText;
        }
        if ((i & 8) != 0) {
            str4 = editPlanPageParam.planName;
        }
        if ((i & 16) != 0) {
            bool = editPlanPageParam.canDeletePlan;
        }
        if ((i & 32) != 0) {
            bool2 = editPlanPageParam.canChangeDate;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return editPlanPageParam.copy(str, str2, str3, str4, bool3, bool4);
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
    public final String getPlanDateText() {
        return this.planDateText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlanName() {
        return this.planName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getCanDeletePlan() {
        return this.canDeletePlan;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getCanChangeDate() {
        return this.canChangeDate;
    }

    public final EditPlanPageParam copy(String planId, String planDate, String planDateText, String planName, Boolean canDeletePlan, Boolean canChangeDate) {
        return new EditPlanPageParam(planId, planDate, planDateText, planName, canDeletePlan, canChangeDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditPlanPageParam)) {
            return false;
        }
        EditPlanPageParam editPlanPageParam = (EditPlanPageParam) other;
        return Intrinsics.areEqual(this.planId, editPlanPageParam.planId) && Intrinsics.areEqual(this.planDate, editPlanPageParam.planDate) && Intrinsics.areEqual(this.planDateText, editPlanPageParam.planDateText) && Intrinsics.areEqual(this.planName, editPlanPageParam.planName) && Intrinsics.areEqual(this.canDeletePlan, editPlanPageParam.canDeletePlan) && Intrinsics.areEqual(this.canChangeDate, editPlanPageParam.canChangeDate);
    }

    public final Boolean getCanChangeDate() {
        return this.canChangeDate;
    }

    public final Boolean getCanDeletePlan() {
        return this.canDeletePlan;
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

    public final String getPlanName() {
        return this.planName;
    }

    public int hashCode() {
        String str = this.planId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.planDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.planDateText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.planName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.canDeletePlan;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canChangeDate;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final void setCanChangeDate(Boolean bool) {
        this.canChangeDate = bool;
    }

    public final void setCanDeletePlan(Boolean bool) {
        this.canDeletePlan = bool;
    }

    public final void setPlanDate(String str) {
        this.planDate = str;
    }

    public final void setPlanDateText(String str) {
        this.planDateText = str;
    }

    public final void setPlanId(String str) {
        this.planId = str;
    }

    public final void setPlanName(String str) {
        this.planName = str;
    }

    public String toString() {
        return "EditPlanPageParam(planId=" + this.planId + ", planDate=" + this.planDate + ", planDateText=" + this.planDateText + ", planName=" + this.planName + ", canDeletePlan=" + this.canDeletePlan + ", canChangeDate=" + this.canChangeDate + ")";
    }
}
