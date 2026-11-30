package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/DetailListModel;", "", "subtitle", "", "facetList", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/facilityui/model/FinderItem;)V", "getSubtitle", "()Ljava/lang/String;", "getFacetList", "()Ljava/util/List;", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DetailListModel {
    private final List<FacilityFacet> facetList;
    private final FinderItem finderItem;
    private final String subtitle;

    public DetailListModel(String str, List<FacilityFacet> list, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.subtitle = str;
        this.facetList = list;
        this.finderItem = finderItem;
    }

    public /* synthetic */ DetailListModel(String str, List list, FinderItem finderItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, finderItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailListModel copy$default(DetailListModel detailListModel, String str, List list, FinderItem finderItem, int i, Object obj) {
        if ((i & 1) != 0) {
            str = detailListModel.subtitle;
        }
        if ((i & 2) != 0) {
            list = detailListModel.facetList;
        }
        if ((i & 4) != 0) {
            finderItem = detailListModel.finderItem;
        }
        return detailListModel.copy(str, list, finderItem);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<FacilityFacet> component2() {
        return this.facetList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final DetailListModel copy(String subtitle, List<FacilityFacet> facetList, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return new DetailListModel(subtitle, facetList, finderItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailListModel)) {
            return false;
        }
        DetailListModel detailListModel = (DetailListModel) other;
        return Intrinsics.areEqual(this.subtitle, detailListModel.subtitle) && Intrinsics.areEqual(this.facetList, detailListModel.facetList) && Intrinsics.areEqual(this.finderItem, detailListModel.finderItem);
    }

    public final List<FacilityFacet> getFacetList() {
        return this.facetList;
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public int hashCode() {
        String str = this.subtitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<FacilityFacet> list = this.facetList;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.finderItem.hashCode();
    }

    public String toString() {
        return "DetailListModel(subtitle=" + this.subtitle + ", facetList=" + this.facetList + ", finderItem=" + this.finderItem + ")";
    }
}
