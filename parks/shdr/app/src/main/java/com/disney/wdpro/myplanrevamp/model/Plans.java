package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/Plans;", "Ljava/io/Serializable;", "planDateText", "", "itemQuantityDescription", "planName", "planId", FacialPassConstants.KEY_REQUEST_SOURCE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlanDateText", "()Ljava/lang/String;", "setPlanDateText", "(Ljava/lang/String;)V", "getItemQuantityDescription", "setItemQuantityDescription", "getPlanName", "setPlanName", "getPlanId", "setPlanId", "getSource", "setSource", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Plans implements Serializable {
    private String itemQuantityDescription;
    private String planDateText;
    private String planId;
    private String planName;
    private String source;

    public Plans() {
        this(null, null, null, null, null, 31, null);
    }

    public Plans(String str, String str2, String str3, String str4, String str5) {
        this.planDateText = str;
        this.itemQuantityDescription = str2;
        this.planName = str3;
        this.planId = str4;
        this.source = str5;
    }

    public /* synthetic */ Plans(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }

    public static /* synthetic */ Plans copy$default(Plans plans, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = plans.planDateText;
        }
        if ((i & 2) != 0) {
            str2 = plans.itemQuantityDescription;
        }
        if ((i & 4) != 0) {
            str3 = plans.planName;
        }
        if ((i & 8) != 0) {
            str4 = plans.planId;
        }
        if ((i & 16) != 0) {
            str5 = plans.source;
        }
        String str6 = str5;
        String str7 = str3;
        return plans.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanDateText() {
        return this.planDateText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemQuantityDescription() {
        return this.itemQuantityDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlanName() {
        return this.planName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final Plans copy(String planDateText, String itemQuantityDescription, String planName, String planId, String source) {
        return new Plans(planDateText, itemQuantityDescription, planName, planId, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Plans)) {
            return false;
        }
        Plans plans = (Plans) other;
        return Intrinsics.areEqual(this.planDateText, plans.planDateText) && Intrinsics.areEqual(this.itemQuantityDescription, plans.itemQuantityDescription) && Intrinsics.areEqual(this.planName, plans.planName) && Intrinsics.areEqual(this.planId, plans.planId) && Intrinsics.areEqual(this.source, plans.source);
    }

    public final String getItemQuantityDescription() {
        return this.itemQuantityDescription;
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

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        String str = this.planDateText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemQuantityDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.planName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.planId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.source;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setItemQuantityDescription(String str) {
        this.itemQuantityDescription = str;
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

    public final void setSource(String str) {
        this.source = str;
    }

    public String toString() {
        return "Plans(planDateText=" + this.planDateText + ", itemQuantityDescription=" + this.itemQuantityDescription + ", planName=" + this.planName + ", planId=" + this.planId + ", source=" + this.source + ")";
    }
}
