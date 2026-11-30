package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/model/TodayPlan;", "Ljava/io/Serializable;", "facilities", "", "", "<init>", "(Ljava/util/List;)V", "getFacilities", "()Ljava/util/List;", "setFacilities", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TodayPlan implements Serializable {
    private List<String> facilities;

    /* JADX WARN: Multi-variable type inference failed */
    public TodayPlan() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public TodayPlan(List<String> list) {
        this.facilities = list;
    }

    public /* synthetic */ TodayPlan(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TodayPlan copy$default(TodayPlan todayPlan, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = todayPlan.facilities;
        }
        return todayPlan.copy(list);
    }

    public final List<String> component1() {
        return this.facilities;
    }

    public final TodayPlan copy(List<String> facilities) {
        return new TodayPlan(facilities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TodayPlan) && Intrinsics.areEqual(this.facilities, ((TodayPlan) other).facilities);
    }

    public final List<String> getFacilities() {
        return this.facilities;
    }

    public int hashCode() {
        List<String> list = this.facilities;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setFacilities(List<String> list) {
        this.facilities = list;
    }

    public String toString() {
        return "TodayPlan(facilities=" + this.facilities + ")";
    }
}
