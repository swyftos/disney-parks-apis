package com.disney.wdpro.myplanrevamp.page_param;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanSearchPageParam;", "Ljava/io/Serializable;", "planDate", "", "selectedFacilityIds", "", "addedFacilityIds", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getPlanDate", "()Ljava/lang/String;", "setPlanDate", "(Ljava/lang/String;)V", "getSelectedFacilityIds", "()Ljava/util/List;", "setSelectedFacilityIds", "(Ljava/util/List;)V", "getAddedFacilityIds", "setAddedFacilityIds", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanSearchPageParam implements Serializable {
    private List<String> addedFacilityIds;
    private String planDate;
    private List<String> selectedFacilityIds;

    public MyPlanSearchPageParam(String planDate, List<String> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        this.planDate = planDate;
        this.selectedFacilityIds = list;
        this.addedFacilityIds = list2;
    }

    public /* synthetic */ MyPlanSearchPageParam(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyPlanSearchPageParam copy$default(MyPlanSearchPageParam myPlanSearchPageParam, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanSearchPageParam.planDate;
        }
        if ((i & 2) != 0) {
            list = myPlanSearchPageParam.selectedFacilityIds;
        }
        if ((i & 4) != 0) {
            list2 = myPlanSearchPageParam.addedFacilityIds;
        }
        return myPlanSearchPageParam.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanDate() {
        return this.planDate;
    }

    public final List<String> component2() {
        return this.selectedFacilityIds;
    }

    public final List<String> component3() {
        return this.addedFacilityIds;
    }

    public final MyPlanSearchPageParam copy(String planDate, List<String> selectedFacilityIds, List<String> addedFacilityIds) {
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        return new MyPlanSearchPageParam(planDate, selectedFacilityIds, addedFacilityIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanSearchPageParam)) {
            return false;
        }
        MyPlanSearchPageParam myPlanSearchPageParam = (MyPlanSearchPageParam) other;
        return Intrinsics.areEqual(this.planDate, myPlanSearchPageParam.planDate) && Intrinsics.areEqual(this.selectedFacilityIds, myPlanSearchPageParam.selectedFacilityIds) && Intrinsics.areEqual(this.addedFacilityIds, myPlanSearchPageParam.addedFacilityIds);
    }

    public final List<String> getAddedFacilityIds() {
        return this.addedFacilityIds;
    }

    public final String getPlanDate() {
        return this.planDate;
    }

    public final List<String> getSelectedFacilityIds() {
        return this.selectedFacilityIds;
    }

    public int hashCode() {
        int iHashCode = this.planDate.hashCode() * 31;
        List<String> list = this.selectedFacilityIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.addedFacilityIds;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setAddedFacilityIds(List<String> list) {
        this.addedFacilityIds = list;
    }

    public final void setPlanDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planDate = str;
    }

    public final void setSelectedFacilityIds(List<String> list) {
        this.selectedFacilityIds = list;
    }

    public String toString() {
        return "MyPlanSearchPageParam(planDate=" + this.planDate + ", selectedFacilityIds=" + this.selectedFacilityIds + ", addedFacilityIds=" + this.addedFacilityIds + ")";
    }
}
