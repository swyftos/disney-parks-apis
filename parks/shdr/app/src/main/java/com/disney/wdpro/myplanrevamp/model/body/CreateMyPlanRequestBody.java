package com.disney.wdpro.myplanrevamp.model.body;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/body/CreateMyPlanRequestBody;", "Ljava/io/Serializable;", "planDate", "", "itemList", "", "Lcom/disney/wdpro/myplanrevamp/model/body/MyPlanCreateFacilityId;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPlanDate", "()Ljava/lang/String;", "setPlanDate", "(Ljava/lang/String;)V", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreateMyPlanRequestBody implements Serializable {
    private List<MyPlanCreateFacilityId> itemList;
    private String planDate;

    public CreateMyPlanRequestBody(String planDate, List<MyPlanCreateFacilityId> itemList) {
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.planDate = planDate;
        this.itemList = itemList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateMyPlanRequestBody copy$default(CreateMyPlanRequestBody createMyPlanRequestBody, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createMyPlanRequestBody.planDate;
        }
        if ((i & 2) != 0) {
            list = createMyPlanRequestBody.itemList;
        }
        return createMyPlanRequestBody.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanDate() {
        return this.planDate;
    }

    public final List<MyPlanCreateFacilityId> component2() {
        return this.itemList;
    }

    public final CreateMyPlanRequestBody copy(String planDate, List<MyPlanCreateFacilityId> itemList) {
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new CreateMyPlanRequestBody(planDate, itemList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateMyPlanRequestBody)) {
            return false;
        }
        CreateMyPlanRequestBody createMyPlanRequestBody = (CreateMyPlanRequestBody) other;
        return Intrinsics.areEqual(this.planDate, createMyPlanRequestBody.planDate) && Intrinsics.areEqual(this.itemList, createMyPlanRequestBody.itemList);
    }

    public final List<MyPlanCreateFacilityId> getItemList() {
        return this.itemList;
    }

    public final String getPlanDate() {
        return this.planDate;
    }

    public int hashCode() {
        return (this.planDate.hashCode() * 31) + this.itemList.hashCode();
    }

    public final void setItemList(List<MyPlanCreateFacilityId> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.itemList = list;
    }

    public final void setPlanDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planDate = str;
    }

    public String toString() {
        return "CreateMyPlanRequestBody(planDate=" + this.planDate + ", itemList=" + this.itemList + ")";
    }
}
