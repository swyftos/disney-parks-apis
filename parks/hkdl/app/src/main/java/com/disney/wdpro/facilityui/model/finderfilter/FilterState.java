package com.disney.wdpro.facilityui.model.finderfilter;

import au.q;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.google.common.collect.j0;
import com.google.common.collect.w0;
import e80.r;
import e80.s;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.model.finderfilter.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categoryListItem", "Lcom/google/common/collect/j0;", "Le80/s;", "selectedLocations", "Lcom/google/common/collect/w0;", "Le80/r;", "selectedFilterItems", "Lau/q;", "facilityFilter", "", "analyticsFinderViewType", "", "isPersistentMode", "<init>", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Lcom/google/common/collect/j0;Lcom/google/common/collect/w0;Lau/q;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "b", "()Lcom/disney/wdpro/facility/model/CategoryListItem;", "Lcom/google/common/collect/j0;", "e", "()Lcom/google/common/collect/j0;", "Lcom/google/common/collect/w0;", "d", "()Lcom/google/common/collect/w0;", "Lau/q;", "c", "()Lau/q;", "Ljava/lang/String;", "a", "Z", "f", "()Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FilterState implements Serializable {
    private final String analyticsFinderViewType;
    private final CategoryListItem categoryListItem;
    private final q facilityFilter;
    private final boolean isPersistentMode;
    private final w0<r, s> selectedFilterItems;
    private final j0<s> selectedLocations;

    @JvmOverloads
    public FilterState(CategoryListItem categoryListItem, j0<s> j0Var, w0<r, s> w0Var, q qVar, String str, boolean z) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        Intrinsics.checkNotNullParameter(str, "analyticsFinderViewType");
        this.categoryListItem = categoryListItem;
        this.selectedLocations = j0Var;
        this.selectedFilterItems = w0Var;
        this.facilityFilter = qVar;
        this.analyticsFinderViewType = str;
        this.isPersistentMode = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsFinderViewType() {
        return this.analyticsFinderViewType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CategoryListItem getCategoryListItem() {
        return this.categoryListItem;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final q getFacilityFilter() {
        return this.facilityFilter;
    }

    public final w0<r, s> d() {
        return this.selectedFilterItems;
    }

    public final j0<s> e() {
        return this.selectedLocations;
    }

    public boolean equals(Object other) {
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
        j0<s> j0Var = this.selectedLocations;
        int iHashCode2 = (iHashCode + (j0Var == null ? 0 : j0Var.hashCode())) * 31;
        w0<r, s> w0Var = this.selectedFilterItems;
        int iHashCode3 = (iHashCode2 + (w0Var == null ? 0 : w0Var.hashCode())) * 31;
        q qVar = this.facilityFilter;
        return ((((iHashCode3 + (qVar != null ? qVar.hashCode() : 0)) * 31) + this.analyticsFinderViewType.hashCode()) * 31) + Boolean.hashCode(this.isPersistentMode);
    }

    public String toString() {
        return "FilterState(categoryListItem=" + this.categoryListItem + ", selectedLocations=" + this.selectedLocations + ", selectedFilterItems=" + this.selectedFilterItems + ", facilityFilter=" + this.facilityFilter + ", analyticsFinderViewType=" + this.analyticsFinderViewType + ", isPersistentMode=" + this.isPersistentMode + ")";
    }
}
