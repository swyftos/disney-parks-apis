package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FacilitySearchBean;", "Ljava/io/Serializable;", "result", "", "Lcom/disney/wdpro/facilityui/model/SearchFacilityInfo;", "backFill", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getResult", "()Ljava/util/List;", "getBackFill", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacilitySearchBean implements Serializable {
    private final List<SearchFacilityInfo> backFill;
    private final List<SearchFacilityInfo> result;

    public FacilitySearchBean(List<SearchFacilityInfo> list, List<SearchFacilityInfo> list2) {
        this.result = list;
        this.backFill = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilitySearchBean copy$default(FacilitySearchBean facilitySearchBean, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = facilitySearchBean.result;
        }
        if ((i & 2) != 0) {
            list2 = facilitySearchBean.backFill;
        }
        return facilitySearchBean.copy(list, list2);
    }

    public final List<SearchFacilityInfo> component1() {
        return this.result;
    }

    public final List<SearchFacilityInfo> component2() {
        return this.backFill;
    }

    public final FacilitySearchBean copy(List<SearchFacilityInfo> result, List<SearchFacilityInfo> backFill) {
        return new FacilitySearchBean(result, backFill);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilitySearchBean)) {
            return false;
        }
        FacilitySearchBean facilitySearchBean = (FacilitySearchBean) other;
        return Intrinsics.areEqual(this.result, facilitySearchBean.result) && Intrinsics.areEqual(this.backFill, facilitySearchBean.backFill);
    }

    public final List<SearchFacilityInfo> getBackFill() {
        return this.backFill;
    }

    public final List<SearchFacilityInfo> getResult() {
        return this.result;
    }

    public int hashCode() {
        List<SearchFacilityInfo> list = this.result;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<SearchFacilityInfo> list2 = this.backFill;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "FacilitySearchBean(result=" + this.result + ", backFill=" + this.backFill + ")";
    }
}
