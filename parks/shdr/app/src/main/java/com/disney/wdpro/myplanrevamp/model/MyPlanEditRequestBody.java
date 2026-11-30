package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanEditRequestBody;", "Ljava/io/Serializable;", "planId", "", "planVersion", "planDate", "sortedItems", "", "deleteItems", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getPlanId", "()Ljava/lang/String;", "getPlanVersion", "getPlanDate", "getSortedItems", "()Ljava/util/List;", "getDeleteItems", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanEditRequestBody implements Serializable {
    private final List<String> deleteItems;
    private final String planDate;
    private final String planId;
    private final String planVersion;
    private final List<String> sortedItems;

    public MyPlanEditRequestBody(String planId, String planVersion, String planDate, List<String> sortedItems, List<String> deleteItems) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planVersion, "planVersion");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(sortedItems, "sortedItems");
        Intrinsics.checkNotNullParameter(deleteItems, "deleteItems");
        this.planId = planId;
        this.planVersion = planVersion;
        this.planDate = planDate;
        this.sortedItems = sortedItems;
        this.deleteItems = deleteItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyPlanEditRequestBody copy$default(MyPlanEditRequestBody myPlanEditRequestBody, String str, String str2, String str3, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanEditRequestBody.planId;
        }
        if ((i & 2) != 0) {
            str2 = myPlanEditRequestBody.planVersion;
        }
        if ((i & 4) != 0) {
            str3 = myPlanEditRequestBody.planDate;
        }
        if ((i & 8) != 0) {
            list = myPlanEditRequestBody.sortedItems;
        }
        if ((i & 16) != 0) {
            list2 = myPlanEditRequestBody.deleteItems;
        }
        List list3 = list2;
        String str4 = str3;
        return myPlanEditRequestBody.copy(str, str2, str4, list, list3);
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

    public final List<String> component4() {
        return this.sortedItems;
    }

    public final List<String> component5() {
        return this.deleteItems;
    }

    public final MyPlanEditRequestBody copy(String planId, String planVersion, String planDate, List<String> sortedItems, List<String> deleteItems) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planVersion, "planVersion");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(sortedItems, "sortedItems");
        Intrinsics.checkNotNullParameter(deleteItems, "deleteItems");
        return new MyPlanEditRequestBody(planId, planVersion, planDate, sortedItems, deleteItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanEditRequestBody)) {
            return false;
        }
        MyPlanEditRequestBody myPlanEditRequestBody = (MyPlanEditRequestBody) other;
        return Intrinsics.areEqual(this.planId, myPlanEditRequestBody.planId) && Intrinsics.areEqual(this.planVersion, myPlanEditRequestBody.planVersion) && Intrinsics.areEqual(this.planDate, myPlanEditRequestBody.planDate) && Intrinsics.areEqual(this.sortedItems, myPlanEditRequestBody.sortedItems) && Intrinsics.areEqual(this.deleteItems, myPlanEditRequestBody.deleteItems);
    }

    public final List<String> getDeleteItems() {
        return this.deleteItems;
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

    public final List<String> getSortedItems() {
        return this.sortedItems;
    }

    public int hashCode() {
        return (((((((this.planId.hashCode() * 31) + this.planVersion.hashCode()) * 31) + this.planDate.hashCode()) * 31) + this.sortedItems.hashCode()) * 31) + this.deleteItems.hashCode();
    }

    public String toString() {
        return "MyPlanEditRequestBody(planId=" + this.planId + ", planVersion=" + this.planVersion + ", planDate=" + this.planDate + ", sortedItems=" + this.sortedItems + ", deleteItems=" + this.deleteItems + ")";
    }
}
