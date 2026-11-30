package com.disney.wdpro.myplanrevamp.page_param;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006&"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/page_param/AddMyPlanListParam;", "Ljava/io/Serializable;", "type", "Lcom/disney/wdpro/myplanrevamp/page_param/EntryAddMyPlanListType;", "planDate", "", "<init>", "(Lcom/disney/wdpro/myplanrevamp/page_param/EntryAddMyPlanListType;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/myplanrevamp/page_param/EntryAddMyPlanListType;", "setType", "(Lcom/disney/wdpro/myplanrevamp/page_param/EntryAddMyPlanListType;)V", "getPlanDate", "()Ljava/lang/String;", "setPlanDate", "(Ljava/lang/String;)V", "planId", "getPlanId", "setPlanId", "planVersion", "getPlanVersion", "setPlanVersion", "addedFacilityIds", "", "getAddedFacilityIds", "()Ljava/util/List;", "setAddedFacilityIds", "(Ljava/util/List;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AddMyPlanListParam implements Serializable {
    private List<String> addedFacilityIds;
    private String planDate;
    private String planId;
    private String planVersion;
    private EntryAddMyPlanListType type;

    public AddMyPlanListParam(EntryAddMyPlanListType type, String planDate) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        this.type = type;
        this.planDate = planDate;
        this.planId = "";
        this.planVersion = "";
        this.addedFacilityIds = CollectionsKt.emptyList();
    }

    public static /* synthetic */ AddMyPlanListParam copy$default(AddMyPlanListParam addMyPlanListParam, EntryAddMyPlanListType entryAddMyPlanListType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            entryAddMyPlanListType = addMyPlanListParam.type;
        }
        if ((i & 2) != 0) {
            str = addMyPlanListParam.planDate;
        }
        return addMyPlanListParam.copy(entryAddMyPlanListType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EntryAddMyPlanListType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlanDate() {
        return this.planDate;
    }

    public final AddMyPlanListParam copy(EntryAddMyPlanListType type, String planDate) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        return new AddMyPlanListParam(type, planDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddMyPlanListParam)) {
            return false;
        }
        AddMyPlanListParam addMyPlanListParam = (AddMyPlanListParam) other;
        return this.type == addMyPlanListParam.type && Intrinsics.areEqual(this.planDate, addMyPlanListParam.planDate);
    }

    public final List<String> getAddedFacilityIds() {
        return this.addedFacilityIds;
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

    public final EntryAddMyPlanListType getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.planDate.hashCode();
    }

    public final void setAddedFacilityIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addedFacilityIds = list;
    }

    public final void setPlanDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planDate = str;
    }

    public final void setPlanId(String str) {
        this.planId = str;
    }

    public final void setPlanVersion(String str) {
        this.planVersion = str;
    }

    public final void setType(EntryAddMyPlanListType entryAddMyPlanListType) {
        Intrinsics.checkNotNullParameter(entryAddMyPlanListType, "<set-?>");
        this.type = entryAddMyPlanListType;
    }

    public String toString() {
        return "AddMyPlanListParam(type=" + this.type + ", planDate=" + this.planDate + ")";
    }
}
