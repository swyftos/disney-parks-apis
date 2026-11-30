package com.disney.wdpro.myplanrevamp.model.body;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/body/MyPlanCreateFacilityId;", "Ljava/io/Serializable;", "facilityId", "", "itemOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "setFacilityId", "(Ljava/lang/String;)V", "getItemOrder", "setItemOrder", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanCreateFacilityId implements Serializable {
    private String facilityId;
    private String itemOrder;

    public MyPlanCreateFacilityId(String facilityId, String itemOrder) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(itemOrder, "itemOrder");
        this.facilityId = facilityId;
        this.itemOrder = itemOrder;
    }

    public static /* synthetic */ MyPlanCreateFacilityId copy$default(MyPlanCreateFacilityId myPlanCreateFacilityId, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanCreateFacilityId.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = myPlanCreateFacilityId.itemOrder;
        }
        return myPlanCreateFacilityId.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemOrder() {
        return this.itemOrder;
    }

    public final MyPlanCreateFacilityId copy(String facilityId, String itemOrder) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(itemOrder, "itemOrder");
        return new MyPlanCreateFacilityId(facilityId, itemOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanCreateFacilityId)) {
            return false;
        }
        MyPlanCreateFacilityId myPlanCreateFacilityId = (MyPlanCreateFacilityId) other;
        return Intrinsics.areEqual(this.facilityId, myPlanCreateFacilityId.facilityId) && Intrinsics.areEqual(this.itemOrder, myPlanCreateFacilityId.itemOrder);
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getItemOrder() {
        return this.itemOrder;
    }

    public int hashCode() {
        return (this.facilityId.hashCode() * 31) + this.itemOrder.hashCode();
    }

    public final void setFacilityId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.facilityId = str;
    }

    public final void setItemOrder(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemOrder = str;
    }

    public String toString() {
        return "MyPlanCreateFacilityId(facilityId=" + this.facilityId + ", itemOrder=" + this.itemOrder + ")";
    }
}
