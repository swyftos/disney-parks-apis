package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JG\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\nHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001b¨\u0006("}, d2 = {"Lcom/disney/wdpro/facilityui/model/FilterState;", "Ljava/io/Serializable;", "selectedFacilityType", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "filterSelectedLocations", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/facilityui/model/finderfilter/FinderFacetItem;", "facilityFilter", "Lcom/disney/wdpro/facilityui/model/FacilityFilter;", "analyticsFinderViewType", "", "isPersistentMode", "", "<init>", "(Lcom/disney/wdpro/facilityui/model/FacilityType;Ljava/util/ArrayList;Lcom/disney/wdpro/facilityui/model/FacilityFilter;Ljava/lang/String;Z)V", "getSelectedFacilityType", "()Lcom/disney/wdpro/facilityui/model/FacilityType;", "setSelectedFacilityType", "(Lcom/disney/wdpro/facilityui/model/FacilityType;)V", "getFilterSelectedLocations", "()Ljava/util/ArrayList;", "setFilterSelectedLocations", "(Ljava/util/ArrayList;)V", "getFacilityFilter", "()Lcom/disney/wdpro/facilityui/model/FacilityFilter;", "getAnalyticsFinderViewType", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FilterState implements Serializable {
    private final String analyticsFinderViewType;
    private final FacilityFilter facilityFilter;
    private ArrayList<FinderFacetItem> filterSelectedLocations;
    private final boolean isPersistentMode;
    private FacilityType selectedFacilityType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterState(FacilityType facilityType, String analyticsFinderViewType) {
        this(facilityType, null, null, analyticsFinderViewType, false, 22, null);
        Intrinsics.checkNotNullParameter(analyticsFinderViewType, "analyticsFinderViewType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterState(FacilityType facilityType, ArrayList<FinderFacetItem> arrayList, FacilityFilter facilityFilter, String analyticsFinderViewType) {
        this(facilityType, arrayList, facilityFilter, analyticsFinderViewType, false, 16, null);
        Intrinsics.checkNotNullParameter(analyticsFinderViewType, "analyticsFinderViewType");
    }

    public FilterState(FacilityType facilityType, ArrayList<FinderFacetItem> arrayList, FacilityFilter facilityFilter, String analyticsFinderViewType, boolean z) {
        Intrinsics.checkNotNullParameter(analyticsFinderViewType, "analyticsFinderViewType");
        this.selectedFacilityType = facilityType;
        this.filterSelectedLocations = arrayList;
        this.facilityFilter = facilityFilter;
        this.analyticsFinderViewType = analyticsFinderViewType;
        this.isPersistentMode = z;
    }

    public /* synthetic */ FilterState(FacilityType facilityType, ArrayList arrayList, FacilityFilter facilityFilter, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : facilityType, (i & 2) != 0 ? null : arrayList, (i & 4) != 0 ? null : facilityFilter, str, (i & 16) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterState(FacilityType facilityType, ArrayList<FinderFacetItem> arrayList, String analyticsFinderViewType) {
        this(facilityType, arrayList, null, analyticsFinderViewType, false, 20, null);
        Intrinsics.checkNotNullParameter(analyticsFinderViewType, "analyticsFinderViewType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterState(String analyticsFinderViewType) {
        this(null, null, null, analyticsFinderViewType, false, 23, null);
        Intrinsics.checkNotNullParameter(analyticsFinderViewType, "analyticsFinderViewType");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterState copy$default(FilterState filterState, FacilityType facilityType, ArrayList arrayList, FacilityFilter facilityFilter, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            facilityType = filterState.selectedFacilityType;
        }
        if ((i & 2) != 0) {
            arrayList = filterState.filterSelectedLocations;
        }
        if ((i & 4) != 0) {
            facilityFilter = filterState.facilityFilter;
        }
        if ((i & 8) != 0) {
            str = filterState.analyticsFinderViewType;
        }
        if ((i & 16) != 0) {
            z = filterState.isPersistentMode;
        }
        boolean z2 = z;
        FacilityFilter facilityFilter2 = facilityFilter;
        return filterState.copy(facilityType, arrayList, facilityFilter2, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FacilityType getSelectedFacilityType() {
        return this.selectedFacilityType;
    }

    public final ArrayList<FinderFacetItem> component2() {
        return this.filterSelectedLocations;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FacilityFilter getFacilityFilter() {
        return this.facilityFilter;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnalyticsFinderViewType() {
        return this.analyticsFinderViewType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsPersistentMode() {
        return this.isPersistentMode;
    }

    public final FilterState copy(FacilityType selectedFacilityType, ArrayList<FinderFacetItem> filterSelectedLocations, FacilityFilter facilityFilter, String analyticsFinderViewType, boolean isPersistentMode) {
        Intrinsics.checkNotNullParameter(analyticsFinderViewType, "analyticsFinderViewType");
        return new FilterState(selectedFacilityType, filterSelectedLocations, facilityFilter, analyticsFinderViewType, isPersistentMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterState)) {
            return false;
        }
        FilterState filterState = (FilterState) other;
        return Intrinsics.areEqual(this.selectedFacilityType, filterState.selectedFacilityType) && Intrinsics.areEqual(this.filterSelectedLocations, filterState.filterSelectedLocations) && Intrinsics.areEqual(this.facilityFilter, filterState.facilityFilter) && Intrinsics.areEqual(this.analyticsFinderViewType, filterState.analyticsFinderViewType) && this.isPersistentMode == filterState.isPersistentMode;
    }

    public final String getAnalyticsFinderViewType() {
        return this.analyticsFinderViewType;
    }

    public final FacilityFilter getFacilityFilter() {
        return this.facilityFilter;
    }

    public final ArrayList<FinderFacetItem> getFilterSelectedLocations() {
        return this.filterSelectedLocations;
    }

    public final FacilityType getSelectedFacilityType() {
        return this.selectedFacilityType;
    }

    public int hashCode() {
        FacilityType facilityType = this.selectedFacilityType;
        int iHashCode = (facilityType == null ? 0 : facilityType.hashCode()) * 31;
        ArrayList<FinderFacetItem> arrayList = this.filterSelectedLocations;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        FacilityFilter facilityFilter = this.facilityFilter;
        return ((((iHashCode2 + (facilityFilter != null ? facilityFilter.hashCode() : 0)) * 31) + this.analyticsFinderViewType.hashCode()) * 31) + Boolean.hashCode(this.isPersistentMode);
    }

    public final boolean isPersistentMode() {
        return this.isPersistentMode;
    }

    public final void setFilterSelectedLocations(ArrayList<FinderFacetItem> arrayList) {
        this.filterSelectedLocations = arrayList;
    }

    public final void setSelectedFacilityType(FacilityType facilityType) {
        this.selectedFacilityType = facilityType;
    }

    public String toString() {
        return "FilterState(selectedFacilityType=" + this.selectedFacilityType + ", filterSelectedLocations=" + this.filterSelectedLocations + ", facilityFilter=" + this.facilityFilter + ", analyticsFinderViewType=" + this.analyticsFinderViewType + ", isPersistentMode=" + this.isPersistentMode + ")";
    }
}
