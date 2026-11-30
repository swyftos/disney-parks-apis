package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facialpass.Utils.FacialDeeplinkUtils;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0015\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J8\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/acp/model/GreyscaleModeSetting;", "Ljava/io/Serializable;", "_globalToggle", "", "_tabBarToggle", "pages", "", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)V", "get_globalToggle", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "get_tabBarToggle", "getPages", "()Ljava/util/List;", "globalToggle", "getGlobalToggle", "()Z", "tabBarToggle", "getTabBarToggle", "globalShowGrey", "tabBarShowGrey", "component1", "component2", "component3", UIProperty.action_type_copy, "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/support/acp/model/GreyscaleModeSetting;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GreyscaleModeSetting implements Serializable {

    @SerializedName(FacialDeeplinkUtils.LEARN_MORE)
    private final Boolean _globalToggle;

    @SerializedName("tabbarToggle")
    private final Boolean _tabBarToggle;
    private final List<String> pages;

    public GreyscaleModeSetting() {
        this(null, null, null, 7, null);
    }

    public GreyscaleModeSetting(Boolean bool, Boolean bool2, List<String> list) {
        this._globalToggle = bool;
        this._tabBarToggle = bool2;
        this.pages = list;
    }

    public /* synthetic */ GreyscaleModeSetting(Boolean bool, Boolean bool2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GreyscaleModeSetting copy$default(GreyscaleModeSetting greyscaleModeSetting, Boolean bool, Boolean bool2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = greyscaleModeSetting._globalToggle;
        }
        if ((i & 2) != 0) {
            bool2 = greyscaleModeSetting._tabBarToggle;
        }
        if ((i & 4) != 0) {
            list = greyscaleModeSetting.pages;
        }
        return greyscaleModeSetting.copy(bool, bool2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean get_globalToggle() {
        return this._globalToggle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean get_tabBarToggle() {
        return this._tabBarToggle;
    }

    public final List<String> component3() {
        return this.pages;
    }

    public final GreyscaleModeSetting copy(Boolean _globalToggle, Boolean _tabBarToggle, List<String> pages) {
        return new GreyscaleModeSetting(_globalToggle, _tabBarToggle, pages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GreyscaleModeSetting)) {
            return false;
        }
        GreyscaleModeSetting greyscaleModeSetting = (GreyscaleModeSetting) other;
        return Intrinsics.areEqual(this._globalToggle, greyscaleModeSetting._globalToggle) && Intrinsics.areEqual(this._tabBarToggle, greyscaleModeSetting._tabBarToggle) && Intrinsics.areEqual(this.pages, greyscaleModeSetting.pages);
    }

    public final boolean getGlobalToggle() {
        Boolean bool = this._globalToggle;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final List<String> getPages() {
        return this.pages;
    }

    public final boolean getTabBarToggle() {
        Boolean bool = this._tabBarToggle;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Boolean get_globalToggle() {
        return this._globalToggle;
    }

    public final Boolean get_tabBarToggle() {
        return this._tabBarToggle;
    }

    public final boolean globalShowGrey() {
        return getGlobalToggle();
    }

    public int hashCode() {
        Boolean bool = this._globalToggle;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this._tabBarToggle;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list = this.pages;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final boolean tabBarShowGrey() {
        return getTabBarToggle() && getGlobalToggle();
    }

    public String toString() {
        return "GreyscaleModeSetting(_globalToggle=" + this._globalToggle + ", _tabBarToggle=" + this._tabBarToggle + ", pages=" + this.pages + ")";
    }
}
