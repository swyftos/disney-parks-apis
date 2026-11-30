package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FacilityAddCollectInfo;", "Ljava/io/Serializable;", "crateTime", "", "favouriteList", "", "Lcom/disney/wdpro/facilityui/model/FacilityCollectBean;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCrateTime", "()Ljava/lang/String;", "setCrateTime", "(Ljava/lang/String;)V", "getFavouriteList", "()Ljava/util/List;", "setFavouriteList", "(Ljava/util/List;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacilityAddCollectInfo implements Serializable {
    private String crateTime;
    private List<FacilityCollectBean> favouriteList;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityAddCollectInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public FacilityAddCollectInfo(String str, List<FacilityCollectBean> list) {
        this.crateTime = str;
        this.favouriteList = list;
    }

    public /* synthetic */ FacilityAddCollectInfo(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilityAddCollectInfo copy$default(FacilityAddCollectInfo facilityAddCollectInfo, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facilityAddCollectInfo.crateTime;
        }
        if ((i & 2) != 0) {
            list = facilityAddCollectInfo.favouriteList;
        }
        return facilityAddCollectInfo.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCrateTime() {
        return this.crateTime;
    }

    public final List<FacilityCollectBean> component2() {
        return this.favouriteList;
    }

    public final FacilityAddCollectInfo copy(String crateTime, List<FacilityCollectBean> favouriteList) {
        return new FacilityAddCollectInfo(crateTime, favouriteList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityAddCollectInfo)) {
            return false;
        }
        FacilityAddCollectInfo facilityAddCollectInfo = (FacilityAddCollectInfo) other;
        return Intrinsics.areEqual(this.crateTime, facilityAddCollectInfo.crateTime) && Intrinsics.areEqual(this.favouriteList, facilityAddCollectInfo.favouriteList);
    }

    public final String getCrateTime() {
        return this.crateTime;
    }

    public final List<FacilityCollectBean> getFavouriteList() {
        return this.favouriteList;
    }

    public int hashCode() {
        String str = this.crateTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<FacilityCollectBean> list = this.favouriteList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final void setCrateTime(String str) {
        this.crateTime = str;
    }

    public final void setFavouriteList(List<FacilityCollectBean> list) {
        this.favouriteList = list;
    }

    public String toString() {
        return "FacilityAddCollectInfo(crateTime=" + this.crateTime + ", favouriteList=" + this.favouriteList + ")";
    }
}
