package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/GroupPlans;", "Ljava/io/Serializable;", "groupTitle", "", "plans", "", "Lcom/disney/wdpro/myplanrevamp/model/Plans;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getGroupTitle", "()Ljava/lang/String;", "setGroupTitle", "(Ljava/lang/String;)V", "getPlans", "()Ljava/util/List;", "setPlans", "(Ljava/util/List;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GroupPlans implements Serializable {
    private String groupTitle;
    private List<Plans> plans;

    /* JADX WARN: Multi-variable type inference failed */
    public GroupPlans() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public GroupPlans(String str, List<Plans> list) {
        this.groupTitle = str;
        this.plans = list;
    }

    public /* synthetic */ GroupPlans(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupPlans copy$default(GroupPlans groupPlans, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = groupPlans.groupTitle;
        }
        if ((i & 2) != 0) {
            list = groupPlans.plans;
        }
        return groupPlans.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroupTitle() {
        return this.groupTitle;
    }

    public final List<Plans> component2() {
        return this.plans;
    }

    public final GroupPlans copy(String groupTitle, List<Plans> plans) {
        return new GroupPlans(groupTitle, plans);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupPlans)) {
            return false;
        }
        GroupPlans groupPlans = (GroupPlans) other;
        return Intrinsics.areEqual(this.groupTitle, groupPlans.groupTitle) && Intrinsics.areEqual(this.plans, groupPlans.plans);
    }

    public final String getGroupTitle() {
        return this.groupTitle;
    }

    public final List<Plans> getPlans() {
        return this.plans;
    }

    public int hashCode() {
        String str = this.groupTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Plans> list = this.plans;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final void setGroupTitle(String str) {
        this.groupTitle = str;
    }

    public final void setPlans(List<Plans> list) {
        this.plans = list;
    }

    public String toString() {
        return "GroupPlans(groupTitle=" + this.groupTitle + ", plans=" + this.plans + ")";
    }
}
