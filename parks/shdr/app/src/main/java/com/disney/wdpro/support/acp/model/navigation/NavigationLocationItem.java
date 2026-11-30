package com.disney.wdpro.support.acp.model.navigation;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;", "Ljava/io/Serializable;", "toggleOff", "", "name", "", "description", "icon", "coordinate", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationCoordinate;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/navigation/NavigationCoordinate;)V", "getToggleOff", "()Ljava/lang/Boolean;", "setToggleOff", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getIcon", "setIcon", "getCoordinate", "()Lcom/disney/wdpro/support/acp/model/navigation/NavigationCoordinate;", "setCoordinate", "(Lcom/disney/wdpro/support/acp/model/navigation/NavigationCoordinate;)V", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/navigation/NavigationCoordinate;)Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NavigationLocationItem implements Serializable {
    private NavigationCoordinate coordinate;
    private String description;
    private String icon;
    private String name;
    private Boolean toggleOff;

    public NavigationLocationItem() {
        this(null, null, null, null, null, 31, null);
    }

    public NavigationLocationItem(Boolean bool, String str, String str2, String str3, NavigationCoordinate navigationCoordinate) {
        this.toggleOff = bool;
        this.name = str;
        this.description = str2;
        this.icon = str3;
        this.coordinate = navigationCoordinate;
    }

    public /* synthetic */ NavigationLocationItem(Boolean bool, String str, String str2, String str3, NavigationCoordinate navigationCoordinate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : navigationCoordinate);
    }

    public static /* synthetic */ NavigationLocationItem copy$default(NavigationLocationItem navigationLocationItem, Boolean bool, String str, String str2, String str3, NavigationCoordinate navigationCoordinate, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = navigationLocationItem.toggleOff;
        }
        if ((i & 2) != 0) {
            str = navigationLocationItem.name;
        }
        if ((i & 4) != 0) {
            str2 = navigationLocationItem.description;
        }
        if ((i & 8) != 0) {
            str3 = navigationLocationItem.icon;
        }
        if ((i & 16) != 0) {
            navigationCoordinate = navigationLocationItem.coordinate;
        }
        NavigationCoordinate navigationCoordinate2 = navigationCoordinate;
        String str4 = str2;
        return navigationLocationItem.copy(bool, str, str4, str3, navigationCoordinate2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getToggleOff() {
        return this.toggleOff;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NavigationCoordinate getCoordinate() {
        return this.coordinate;
    }

    public final NavigationLocationItem copy(Boolean toggleOff, String name, String description, String icon, NavigationCoordinate coordinate) {
        return new NavigationLocationItem(toggleOff, name, description, icon, coordinate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationLocationItem)) {
            return false;
        }
        NavigationLocationItem navigationLocationItem = (NavigationLocationItem) other;
        return Intrinsics.areEqual(this.toggleOff, navigationLocationItem.toggleOff) && Intrinsics.areEqual(this.name, navigationLocationItem.name) && Intrinsics.areEqual(this.description, navigationLocationItem.description) && Intrinsics.areEqual(this.icon, navigationLocationItem.icon) && Intrinsics.areEqual(this.coordinate, navigationLocationItem.coordinate);
    }

    public final NavigationCoordinate getCoordinate() {
        return this.coordinate;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getToggleOff() {
        return this.toggleOff;
    }

    public int hashCode() {
        Boolean bool = this.toggleOff;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        NavigationCoordinate navigationCoordinate = this.coordinate;
        return iHashCode4 + (navigationCoordinate != null ? navigationCoordinate.hashCode() : 0);
    }

    public final void setCoordinate(NavigationCoordinate navigationCoordinate) {
        this.coordinate = navigationCoordinate;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setToggleOff(Boolean bool) {
        this.toggleOff = bool;
    }

    public String toString() {
        return "NavigationLocationItem(toggleOff=" + this.toggleOff + ", name=" + this.name + ", description=" + this.description + ", icon=" + this.icon + ", coordinate=" + this.coordinate + ")";
    }
}
