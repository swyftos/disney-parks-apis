package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facility.dto.FacetGroupWrapperDTO;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FavoriteList;", "", "facilityIds", "", "", "facetBO", "Lcom/disney/wdpro/facility/dto/FacetGroupWrapperDTO;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/facility/dto/FacetGroupWrapperDTO;)V", "getFacilityIds", "()Ljava/util/List;", "getFacetBO", "()Lcom/disney/wdpro/facility/dto/FacetGroupWrapperDTO;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FavoriteList {
    private final FacetGroupWrapperDTO facetBO;
    private final List<String> facilityIds;

    public FavoriteList(List<String> facilityIds, FacetGroupWrapperDTO facetBO) {
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        Intrinsics.checkNotNullParameter(facetBO, "facetBO");
        this.facilityIds = facilityIds;
        this.facetBO = facetBO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavoriteList copy$default(FavoriteList favoriteList, List list, FacetGroupWrapperDTO facetGroupWrapperDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            list = favoriteList.facilityIds;
        }
        if ((i & 2) != 0) {
            facetGroupWrapperDTO = favoriteList.facetBO;
        }
        return favoriteList.copy(list, facetGroupWrapperDTO);
    }

    public final List<String> component1() {
        return this.facilityIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FacetGroupWrapperDTO getFacetBO() {
        return this.facetBO;
    }

    public final FavoriteList copy(List<String> facilityIds, FacetGroupWrapperDTO facetBO) {
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        Intrinsics.checkNotNullParameter(facetBO, "facetBO");
        return new FavoriteList(facilityIds, facetBO);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteList)) {
            return false;
        }
        FavoriteList favoriteList = (FavoriteList) other;
        return Intrinsics.areEqual(this.facilityIds, favoriteList.facilityIds) && Intrinsics.areEqual(this.facetBO, favoriteList.facetBO);
    }

    public final FacetGroupWrapperDTO getFacetBO() {
        return this.facetBO;
    }

    public final List<String> getFacilityIds() {
        return this.facilityIds;
    }

    public int hashCode() {
        return (this.facilityIds.hashCode() * 31) + this.facetBO.hashCode();
    }

    public String toString() {
        return "FavoriteList(facilityIds=" + this.facilityIds + ", facetBO=" + this.facetBO + ")";
    }
}
