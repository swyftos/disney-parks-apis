package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMap;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0017\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nHÆ\u0003J\u0017\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0017\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0017\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0017\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rHÆ\u0003J\u0017\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rHÆ\u0003JÃ\u0001\u0010-\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u000bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u001f\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u001f\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001f¨\u00064"}, d2 = {"Lcom/disney/wdpro/facilityui/model/PinStackDialogData;", "", "facilities", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "schedulesEvent", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", FinderInfoWindowDialogFragment.ANCESTORS, "Lcom/google/common/collect/ImmutableMap;", "", FinderInfoWindowDialogFragment.FACILITY_FACETS, "Lcom/google/common/collect/ArrayListMultimap;", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "listFacets", "detailFacets", "facilityTickets", "Lcom/disney/wdpro/facility/model/RelatedTickets;", "facilityCoupons", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;Lcom/disney/wdpro/facilityui/event/SchedulesEvent;Lcom/google/common/collect/ImmutableMap;Lcom/google/common/collect/ArrayListMultimap;Lcom/google/common/collect/ArrayListMultimap;Lcom/google/common/collect/ArrayListMultimap;Lcom/google/common/collect/ArrayListMultimap;Lcom/google/common/collect/ArrayListMultimap;)V", "getFacilities", "()Ljava/util/List;", "getWaitTimesEvent", "()Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "getSchedulesEvent", "()Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "getAncestors", "()Lcom/google/common/collect/ImmutableMap;", "getFacilityFacets", "()Lcom/google/common/collect/ArrayListMultimap;", "getListFacets", "getDetailFacets", "getFacilityTickets", "getFacilityCoupons", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PinStackDialogData {
    private final ImmutableMap<String, FinderItem> ancestors;
    private final ArrayListMultimap<String, FacilityFacet> detailFacets;
    private final List<FinderItem> facilities;
    private final ArrayListMultimap<String, String> facilityCoupons;
    private final ArrayListMultimap<String, FacilityFacet> facilityFacets;
    private final ArrayListMultimap<String, RelatedTickets> facilityTickets;
    private final ArrayListMultimap<String, FacilityFacet> listFacets;
    private final SchedulesEvent schedulesEvent;
    private final WaitTimesEvent waitTimesEvent;

    public PinStackDialogData(List<FinderItem> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, ImmutableMap<String, FinderItem> immutableMap, ArrayListMultimap<String, FacilityFacet> arrayListMultimap, ArrayListMultimap<String, FacilityFacet> arrayListMultimap2, ArrayListMultimap<String, FacilityFacet> arrayListMultimap3, ArrayListMultimap<String, RelatedTickets> arrayListMultimap4, ArrayListMultimap<String, String> arrayListMultimap5) {
        this.facilities = list;
        this.waitTimesEvent = waitTimesEvent;
        this.schedulesEvent = schedulesEvent;
        this.ancestors = immutableMap;
        this.facilityFacets = arrayListMultimap;
        this.listFacets = arrayListMultimap2;
        this.detailFacets = arrayListMultimap3;
        this.facilityTickets = arrayListMultimap4;
        this.facilityCoupons = arrayListMultimap5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PinStackDialogData copy$default(PinStackDialogData pinStackDialogData, List list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, ImmutableMap immutableMap, ArrayListMultimap arrayListMultimap, ArrayListMultimap arrayListMultimap2, ArrayListMultimap arrayListMultimap3, ArrayListMultimap arrayListMultimap4, ArrayListMultimap arrayListMultimap5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pinStackDialogData.facilities;
        }
        if ((i & 2) != 0) {
            waitTimesEvent = pinStackDialogData.waitTimesEvent;
        }
        if ((i & 4) != 0) {
            schedulesEvent = pinStackDialogData.schedulesEvent;
        }
        if ((i & 8) != 0) {
            immutableMap = pinStackDialogData.ancestors;
        }
        if ((i & 16) != 0) {
            arrayListMultimap = pinStackDialogData.facilityFacets;
        }
        if ((i & 32) != 0) {
            arrayListMultimap2 = pinStackDialogData.listFacets;
        }
        if ((i & 64) != 0) {
            arrayListMultimap3 = pinStackDialogData.detailFacets;
        }
        if ((i & 128) != 0) {
            arrayListMultimap4 = pinStackDialogData.facilityTickets;
        }
        if ((i & 256) != 0) {
            arrayListMultimap5 = pinStackDialogData.facilityCoupons;
        }
        ArrayListMultimap arrayListMultimap6 = arrayListMultimap4;
        ArrayListMultimap arrayListMultimap7 = arrayListMultimap5;
        ArrayListMultimap arrayListMultimap8 = arrayListMultimap2;
        ArrayListMultimap arrayListMultimap9 = arrayListMultimap3;
        ArrayListMultimap arrayListMultimap10 = arrayListMultimap;
        SchedulesEvent schedulesEvent2 = schedulesEvent;
        return pinStackDialogData.copy(list, waitTimesEvent, schedulesEvent2, immutableMap, arrayListMultimap10, arrayListMultimap8, arrayListMultimap9, arrayListMultimap6, arrayListMultimap7);
    }

    public final List<FinderItem> component1() {
        return this.facilities;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WaitTimesEvent getWaitTimesEvent() {
        return this.waitTimesEvent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SchedulesEvent getSchedulesEvent() {
        return this.schedulesEvent;
    }

    public final ImmutableMap<String, FinderItem> component4() {
        return this.ancestors;
    }

    public final ArrayListMultimap<String, FacilityFacet> component5() {
        return this.facilityFacets;
    }

    public final ArrayListMultimap<String, FacilityFacet> component6() {
        return this.listFacets;
    }

    public final ArrayListMultimap<String, FacilityFacet> component7() {
        return this.detailFacets;
    }

    public final ArrayListMultimap<String, RelatedTickets> component8() {
        return this.facilityTickets;
    }

    public final ArrayListMultimap<String, String> component9() {
        return this.facilityCoupons;
    }

    public final PinStackDialogData copy(List<FinderItem> facilities, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, ImmutableMap<String, FinderItem> ancestors, ArrayListMultimap<String, FacilityFacet> facilityFacets, ArrayListMultimap<String, FacilityFacet> listFacets, ArrayListMultimap<String, FacilityFacet> detailFacets, ArrayListMultimap<String, RelatedTickets> facilityTickets, ArrayListMultimap<String, String> facilityCoupons) {
        return new PinStackDialogData(facilities, waitTimesEvent, schedulesEvent, ancestors, facilityFacets, listFacets, detailFacets, facilityTickets, facilityCoupons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinStackDialogData)) {
            return false;
        }
        PinStackDialogData pinStackDialogData = (PinStackDialogData) other;
        return Intrinsics.areEqual(this.facilities, pinStackDialogData.facilities) && Intrinsics.areEqual(this.waitTimesEvent, pinStackDialogData.waitTimesEvent) && Intrinsics.areEqual(this.schedulesEvent, pinStackDialogData.schedulesEvent) && Intrinsics.areEqual(this.ancestors, pinStackDialogData.ancestors) && Intrinsics.areEqual(this.facilityFacets, pinStackDialogData.facilityFacets) && Intrinsics.areEqual(this.listFacets, pinStackDialogData.listFacets) && Intrinsics.areEqual(this.detailFacets, pinStackDialogData.detailFacets) && Intrinsics.areEqual(this.facilityTickets, pinStackDialogData.facilityTickets) && Intrinsics.areEqual(this.facilityCoupons, pinStackDialogData.facilityCoupons);
    }

    public final ImmutableMap<String, FinderItem> getAncestors() {
        return this.ancestors;
    }

    public final ArrayListMultimap<String, FacilityFacet> getDetailFacets() {
        return this.detailFacets;
    }

    public final List<FinderItem> getFacilities() {
        return this.facilities;
    }

    public final ArrayListMultimap<String, String> getFacilityCoupons() {
        return this.facilityCoupons;
    }

    public final ArrayListMultimap<String, FacilityFacet> getFacilityFacets() {
        return this.facilityFacets;
    }

    public final ArrayListMultimap<String, RelatedTickets> getFacilityTickets() {
        return this.facilityTickets;
    }

    public final ArrayListMultimap<String, FacilityFacet> getListFacets() {
        return this.listFacets;
    }

    public final SchedulesEvent getSchedulesEvent() {
        return this.schedulesEvent;
    }

    public final WaitTimesEvent getWaitTimesEvent() {
        return this.waitTimesEvent;
    }

    public int hashCode() {
        List<FinderItem> list = this.facilities;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        WaitTimesEvent waitTimesEvent = this.waitTimesEvent;
        int iHashCode2 = (iHashCode + (waitTimesEvent == null ? 0 : waitTimesEvent.hashCode())) * 31;
        SchedulesEvent schedulesEvent = this.schedulesEvent;
        int iHashCode3 = (iHashCode2 + (schedulesEvent == null ? 0 : schedulesEvent.hashCode())) * 31;
        ImmutableMap<String, FinderItem> immutableMap = this.ancestors;
        int iHashCode4 = (iHashCode3 + (immutableMap == null ? 0 : immutableMap.hashCode())) * 31;
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap = this.facilityFacets;
        int iHashCode5 = (iHashCode4 + (arrayListMultimap == null ? 0 : arrayListMultimap.hashCode())) * 31;
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap2 = this.listFacets;
        int iHashCode6 = (iHashCode5 + (arrayListMultimap2 == null ? 0 : arrayListMultimap2.hashCode())) * 31;
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap3 = this.detailFacets;
        int iHashCode7 = (iHashCode6 + (arrayListMultimap3 == null ? 0 : arrayListMultimap3.hashCode())) * 31;
        ArrayListMultimap<String, RelatedTickets> arrayListMultimap4 = this.facilityTickets;
        int iHashCode8 = (iHashCode7 + (arrayListMultimap4 == null ? 0 : arrayListMultimap4.hashCode())) * 31;
        ArrayListMultimap<String, String> arrayListMultimap5 = this.facilityCoupons;
        return iHashCode8 + (arrayListMultimap5 != null ? arrayListMultimap5.hashCode() : 0);
    }

    public String toString() {
        return "PinStackDialogData(facilities=" + this.facilities + ", waitTimesEvent=" + this.waitTimesEvent + ", schedulesEvent=" + this.schedulesEvent + ", ancestors=" + this.ancestors + ", facilityFacets=" + this.facilityFacets + ", listFacets=" + this.listFacets + ", detailFacets=" + this.detailFacets + ", facilityTickets=" + this.facilityTickets + ", facilityCoupons=" + this.facilityCoupons + ")";
    }
}
