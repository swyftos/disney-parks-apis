package com.disney.wdpro.facilityui.model.finderfilter;

import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.collect.r1;
import com.google.common.collect.v0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.q;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.model.finderfilter.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categoryListItem", "Lcom/google/common/collect/v0;", "Lcom/disney/wdpro/support/filter/w;", "selectedLocations", "Lcom/google/common/collect/r1;", "Lcom/disney/wdpro/support/filter/u;", "selectedFilterItems", "Lro/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", "analyticsFinderViewType", "", "isPersistentMode", "<init>", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Lcom/google/common/collect/v0;Lcom/google/common/collect/r1;Lro/q;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "b", "()Lcom/disney/wdpro/facility/model/CategoryListItem;", "Lcom/google/common/collect/v0;", "e", "()Lcom/google/common/collect/v0;", "Lcom/google/common/collect/r1;", "d", "()Lcom/google/common/collect/r1;", "Lro/q;", "c", "()Lro/q;", "Ljava/lang/String;", "a", "Z", "f", "()Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FilterState implements Serializable {

    @NotNull
    private final String analyticsFinderViewType;

    @NotNull
    private final CategoryListItem categoryListItem;

    @Nullable
    private final q facilityFilter;
    private final boolean isPersistentMode;

    @Nullable
    private final r1<u, w> selectedFilterItems;

    @Nullable
    private final v0<w> selectedLocations;

    @JvmOverloads
    public FilterState(@NotNull CategoryListItem categoryListItem, @Nullable v0<w> v0Var, @Nullable r1<u, w> r1Var, @Nullable q qVar, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        Intrinsics.checkNotNullParameter(str, "analyticsFinderViewType");
        this.categoryListItem = categoryListItem;
        this.selectedLocations = v0Var;
        this.selectedFilterItems = r1Var;
        this.facilityFilter = qVar;
        this.analyticsFinderViewType = str;
        this.isPersistentMode = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsFinderViewType() {
        return this.analyticsFinderViewType;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final CategoryListItem getCategoryListItem() {
        return this.categoryListItem;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final q getFacilityFilter() {
        return this.facilityFilter;
    }

    @Nullable
    public final r1<u, w> d() {
        return this.selectedFilterItems;
    }

    @Nullable
    public final v0<w> e() {
        return this.selectedLocations;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterState)) {
            return false;
        }
        FilterState filterState = (FilterState) other;
        return Intrinsics.areEqual(this.categoryListItem, filterState.categoryListItem) && Intrinsics.areEqual(this.selectedLocations, filterState.selectedLocations) && Intrinsics.areEqual(this.selectedFilterItems, filterState.selectedFilterItems) && Intrinsics.areEqual(this.facilityFilter, filterState.facilityFilter) && Intrinsics.areEqual(this.analyticsFinderViewType, filterState.analyticsFinderViewType) && this.isPersistentMode == filterState.isPersistentMode;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsPersistentMode() {
        return this.isPersistentMode;
    }

    public int hashCode() {
        int iHashCode = this.categoryListItem.hashCode() * 31;
        v0<w> v0Var = this.selectedLocations;
        int iHashCode2 = (iHashCode + (v0Var == null ? 0 : v0Var.hashCode())) * 31;
        r1<u, w> r1Var = this.selectedFilterItems;
        int iHashCode3 = (iHashCode2 + (r1Var == null ? 0 : r1Var.hashCode())) * 31;
        q qVar = this.facilityFilter;
        return ((((iHashCode3 + (qVar != null ? qVar.hashCode() : 0)) * 31) + this.analyticsFinderViewType.hashCode()) * 31) + Boolean.hashCode(this.isPersistentMode);
    }

    @NotNull
    public String toString() {
        return "FilterState(categoryListItem=" + this.categoryListItem + ", selectedLocations=" + this.selectedLocations + ", selectedFilterItems=" + this.selectedFilterItems + ", facilityFilter=" + this.facilityFilter + ", analyticsFinderViewType=" + this.analyticsFinderViewType + ", isPersistentMode=" + this.isPersistentMode + ")";
    }

    public /* synthetic */ FilterState(CategoryListItem categoryListItem, v0 v0Var, r1 r1Var, q qVar, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(categoryListItem, (i & 2) != 0 ? null : v0Var, (i & 4) != 0 ? null : r1Var, (i & 8) != 0 ? null : qVar, str, (i & 32) != 0 ? false : z);
    }
}
