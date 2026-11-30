package com.disney.wdpro.facilityui.maps.provider;

import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/MyPlanMapMarkerBean;", "Ljava/io/Serializable;", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "latLng", "Lcom/baidu/mapapi/model/LatLng;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "<init>", "(Ljava/lang/String;Lcom/baidu/mapapi/model/LatLng;Lcom/disney/wdpro/facilityui/model/FinderItem;)V", "getIndex", "()Ljava/lang/String;", "getLatLng", "()Lcom/baidu/mapapi/model/LatLng;", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanMapMarkerBean implements Serializable {
    private final FinderItem finderItem;
    private final String index;
    private final LatLng latLng;

    public MyPlanMapMarkerBean(String index, LatLng latLng, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.index = index;
        this.latLng = latLng;
        this.finderItem = finderItem;
    }

    public static /* synthetic */ MyPlanMapMarkerBean copy$default(MyPlanMapMarkerBean myPlanMapMarkerBean, String str, LatLng latLng, FinderItem finderItem, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanMapMarkerBean.index;
        }
        if ((i & 2) != 0) {
            latLng = myPlanMapMarkerBean.latLng;
        }
        if ((i & 4) != 0) {
            finderItem = myPlanMapMarkerBean.finderItem;
        }
        return myPlanMapMarkerBean.copy(str, latLng, finderItem);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LatLng getLatLng() {
        return this.latLng;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final MyPlanMapMarkerBean copy(String index, LatLng latLng, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return new MyPlanMapMarkerBean(index, latLng, finderItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanMapMarkerBean)) {
            return false;
        }
        MyPlanMapMarkerBean myPlanMapMarkerBean = (MyPlanMapMarkerBean) other;
        return Intrinsics.areEqual(this.index, myPlanMapMarkerBean.index) && Intrinsics.areEqual(this.latLng, myPlanMapMarkerBean.latLng) && Intrinsics.areEqual(this.finderItem, myPlanMapMarkerBean.finderItem);
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final String getIndex() {
        return this.index;
    }

    public final LatLng getLatLng() {
        return this.latLng;
    }

    public int hashCode() {
        return (((this.index.hashCode() * 31) + this.latLng.hashCode()) * 31) + this.finderItem.hashCode();
    }

    public String toString() {
        return "MyPlanMapMarkerBean(index=" + this.index + ", latLng=" + this.latLng + ", finderItem=" + this.finderItem + ")";
    }
}
