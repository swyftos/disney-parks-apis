package com.disney.wdpro.facilityui.fragments.navigation;

import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;", "Ljava/io/Serializable;", "myLocationItem", "Lcom/baidu/mapapi/model/LatLng;", "suggestionItem", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "<init>", "(Lcom/baidu/mapapi/model/LatLng;Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;Lcom/disney/wdpro/facilityui/model/FinderItem;)V", "getMyLocationItem", "()Lcom/baidu/mapapi/model/LatLng;", "setMyLocationItem", "(Lcom/baidu/mapapi/model/LatLng;)V", "getSuggestionItem", "()Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;", "setSuggestionItem", "(Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;)V", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "setFinderItem", "(Lcom/disney/wdpro/facilityui/model/FinderItem;)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NavigationSelectBean implements Serializable {
    private FinderItem finderItem;
    private LatLng myLocationItem;
    private NavigationLocationItem suggestionItem;

    public NavigationSelectBean() {
        this(null, null, null, 7, null);
    }

    public NavigationSelectBean(LatLng latLng, NavigationLocationItem navigationLocationItem, FinderItem finderItem) {
        this.myLocationItem = latLng;
        this.suggestionItem = navigationLocationItem;
        this.finderItem = finderItem;
    }

    public /* synthetic */ NavigationSelectBean(LatLng latLng, NavigationLocationItem navigationLocationItem, FinderItem finderItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : latLng, (i & 2) != 0 ? null : navigationLocationItem, (i & 4) != 0 ? null : finderItem);
    }

    public static /* synthetic */ NavigationSelectBean copy$default(NavigationSelectBean navigationSelectBean, LatLng latLng, NavigationLocationItem navigationLocationItem, FinderItem finderItem, int i, Object obj) {
        if ((i & 1) != 0) {
            latLng = navigationSelectBean.myLocationItem;
        }
        if ((i & 2) != 0) {
            navigationLocationItem = navigationSelectBean.suggestionItem;
        }
        if ((i & 4) != 0) {
            finderItem = navigationSelectBean.finderItem;
        }
        return navigationSelectBean.copy(latLng, navigationLocationItem, finderItem);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatLng getMyLocationItem() {
        return this.myLocationItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NavigationLocationItem getSuggestionItem() {
        return this.suggestionItem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final NavigationSelectBean copy(LatLng myLocationItem, NavigationLocationItem suggestionItem, FinderItem finderItem) {
        return new NavigationSelectBean(myLocationItem, suggestionItem, finderItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationSelectBean)) {
            return false;
        }
        NavigationSelectBean navigationSelectBean = (NavigationSelectBean) other;
        return Intrinsics.areEqual(this.myLocationItem, navigationSelectBean.myLocationItem) && Intrinsics.areEqual(this.suggestionItem, navigationSelectBean.suggestionItem) && Intrinsics.areEqual(this.finderItem, navigationSelectBean.finderItem);
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final LatLng getMyLocationItem() {
        return this.myLocationItem;
    }

    public final NavigationLocationItem getSuggestionItem() {
        return this.suggestionItem;
    }

    public int hashCode() {
        LatLng latLng = this.myLocationItem;
        int iHashCode = (latLng == null ? 0 : latLng.hashCode()) * 31;
        NavigationLocationItem navigationLocationItem = this.suggestionItem;
        int iHashCode2 = (iHashCode + (navigationLocationItem == null ? 0 : navigationLocationItem.hashCode())) * 31;
        FinderItem finderItem = this.finderItem;
        return iHashCode2 + (finderItem != null ? finderItem.hashCode() : 0);
    }

    public final void setFinderItem(FinderItem finderItem) {
        this.finderItem = finderItem;
    }

    public final void setMyLocationItem(LatLng latLng) {
        this.myLocationItem = latLng;
    }

    public final void setSuggestionItem(NavigationLocationItem navigationLocationItem) {
        this.suggestionItem = navigationLocationItem;
    }

    public String toString() {
        return "NavigationSelectBean(myLocationItem=" + this.myLocationItem + ", suggestionItem=" + this.suggestionItem + ", finderItem=" + this.finderItem + ")";
    }
}
