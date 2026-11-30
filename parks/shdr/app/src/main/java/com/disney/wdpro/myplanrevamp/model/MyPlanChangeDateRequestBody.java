package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanChangeDateRequestBody;", "", "planId", "", "newPlanDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlanId", "()Ljava/lang/String;", "setPlanId", "(Ljava/lang/String;)V", "getNewPlanDate", "setNewPlanDate", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanChangeDateRequestBody {
    private String newPlanDate;
    private String planId;

    public MyPlanChangeDateRequestBody(String planId, String newPlanDate) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(newPlanDate, "newPlanDate");
        this.planId = planId;
        this.newPlanDate = newPlanDate;
    }

    public static /* synthetic */ MyPlanChangeDateRequestBody copy$default(MyPlanChangeDateRequestBody myPlanChangeDateRequestBody, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanChangeDateRequestBody.planId;
        }
        if ((i & 2) != 0) {
            str2 = myPlanChangeDateRequestBody.newPlanDate;
        }
        return myPlanChangeDateRequestBody.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNewPlanDate() {
        return this.newPlanDate;
    }

    public final MyPlanChangeDateRequestBody copy(String planId, String newPlanDate) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(newPlanDate, "newPlanDate");
        return new MyPlanChangeDateRequestBody(planId, newPlanDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanChangeDateRequestBody)) {
            return false;
        }
        MyPlanChangeDateRequestBody myPlanChangeDateRequestBody = (MyPlanChangeDateRequestBody) other;
        return Intrinsics.areEqual(this.planId, myPlanChangeDateRequestBody.planId) && Intrinsics.areEqual(this.newPlanDate, myPlanChangeDateRequestBody.newPlanDate);
    }

    public final String getNewPlanDate() {
        return this.newPlanDate;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public int hashCode() {
        return (this.planId.hashCode() * 31) + this.newPlanDate.hashCode();
    }

    public final void setNewPlanDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.newPlanDate = str;
    }

    public final void setPlanId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planId = str;
    }

    public String toString() {
        return "MyPlanChangeDateRequestBody(planId=" + this.planId + ", newPlanDate=" + this.newPlanDate + ")";
    }
}
