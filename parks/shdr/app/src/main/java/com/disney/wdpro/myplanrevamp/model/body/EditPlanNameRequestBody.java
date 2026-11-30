package com.disney.wdpro.myplanrevamp.model.body;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/body/EditPlanNameRequestBody;", "", "planId", "", "newPlanName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlanId", "()Ljava/lang/String;", "getNewPlanName", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EditPlanNameRequestBody {
    private final String newPlanName;
    private final String planId;

    public EditPlanNameRequestBody(String planId, String newPlanName) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(newPlanName, "newPlanName");
        this.planId = planId;
        this.newPlanName = newPlanName;
    }

    public static /* synthetic */ EditPlanNameRequestBody copy$default(EditPlanNameRequestBody editPlanNameRequestBody, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = editPlanNameRequestBody.planId;
        }
        if ((i & 2) != 0) {
            str2 = editPlanNameRequestBody.newPlanName;
        }
        return editPlanNameRequestBody.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNewPlanName() {
        return this.newPlanName;
    }

    public final EditPlanNameRequestBody copy(String planId, String newPlanName) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(newPlanName, "newPlanName");
        return new EditPlanNameRequestBody(planId, newPlanName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditPlanNameRequestBody)) {
            return false;
        }
        EditPlanNameRequestBody editPlanNameRequestBody = (EditPlanNameRequestBody) other;
        return Intrinsics.areEqual(this.planId, editPlanNameRequestBody.planId) && Intrinsics.areEqual(this.newPlanName, editPlanNameRequestBody.newPlanName);
    }

    public final String getNewPlanName() {
        return this.newPlanName;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public int hashCode() {
        return (this.planId.hashCode() * 31) + this.newPlanName.hashCode();
    }

    public String toString() {
        return "EditPlanNameRequestBody(planId=" + this.planId + ", newPlanName=" + this.newPlanName + ")";
    }
}
