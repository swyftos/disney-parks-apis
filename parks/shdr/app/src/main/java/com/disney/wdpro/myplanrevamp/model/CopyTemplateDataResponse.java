package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ&\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/CopyTemplateDataResponse;", "Ljava/io/Serializable;", "planId", "", "twoDayPlan", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getPlanId", "()Ljava/lang/String;", "setPlanId", "(Ljava/lang/String;)V", "getTwoDayPlan", "()Ljava/lang/Boolean;", "setTwoDayPlan", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/myplanrevamp/model/CopyTemplateDataResponse;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CopyTemplateDataResponse implements Serializable {
    private String planId;
    private Boolean twoDayPlan;

    /* JADX WARN: Multi-variable type inference failed */
    public CopyTemplateDataResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public CopyTemplateDataResponse(String str, Boolean bool) {
        this.planId = str;
        this.twoDayPlan = bool;
    }

    public /* synthetic */ CopyTemplateDataResponse(String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ CopyTemplateDataResponse copy$default(CopyTemplateDataResponse copyTemplateDataResponse, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = copyTemplateDataResponse.planId;
        }
        if ((i & 2) != 0) {
            bool = copyTemplateDataResponse.twoDayPlan;
        }
        return copyTemplateDataResponse.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getTwoDayPlan() {
        return this.twoDayPlan;
    }

    public final CopyTemplateDataResponse copy(String planId, Boolean twoDayPlan) {
        return new CopyTemplateDataResponse(planId, twoDayPlan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CopyTemplateDataResponse)) {
            return false;
        }
        CopyTemplateDataResponse copyTemplateDataResponse = (CopyTemplateDataResponse) other;
        return Intrinsics.areEqual(this.planId, copyTemplateDataResponse.planId) && Intrinsics.areEqual(this.twoDayPlan, copyTemplateDataResponse.twoDayPlan);
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final Boolean getTwoDayPlan() {
        return this.twoDayPlan;
    }

    public int hashCode() {
        String str = this.planId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.twoDayPlan;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final void setPlanId(String str) {
        this.planId = str;
    }

    public final void setTwoDayPlan(Boolean bool) {
        this.twoDayPlan = bool;
    }

    public String toString() {
        return "CopyTemplateDataResponse(planId=" + this.planId + ", twoDayPlan=" + this.twoDayPlan + ")";
    }
}
