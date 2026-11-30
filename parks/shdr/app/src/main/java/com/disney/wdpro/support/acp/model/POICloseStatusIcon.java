package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/acp/model/POICloseStatusIcon;", "Ljava/io/Serializable;", "icon", "", "toggleOn", "", "<init>", "(Ljava/lang/String;Z)V", "getIcon", "()Ljava/lang/String;", "getToggleOn", "()Z", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class POICloseStatusIcon implements Serializable {
    private final String icon;
    private final boolean toggleOn;

    public POICloseStatusIcon(String icon, boolean z) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.icon = icon;
        this.toggleOn = z;
    }

    public static /* synthetic */ POICloseStatusIcon copy$default(POICloseStatusIcon pOICloseStatusIcon, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pOICloseStatusIcon.icon;
        }
        if ((i & 2) != 0) {
            z = pOICloseStatusIcon.toggleOn;
        }
        return pOICloseStatusIcon.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getToggleOn() {
        return this.toggleOn;
    }

    public final POICloseStatusIcon copy(String icon, boolean toggleOn) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new POICloseStatusIcon(icon, toggleOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof POICloseStatusIcon)) {
            return false;
        }
        POICloseStatusIcon pOICloseStatusIcon = (POICloseStatusIcon) other;
        return Intrinsics.areEqual(this.icon, pOICloseStatusIcon.icon) && this.toggleOn == pOICloseStatusIcon.toggleOn;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final boolean getToggleOn() {
        return this.toggleOn;
    }

    public int hashCode() {
        return (this.icon.hashCode() * 31) + Boolean.hashCode(this.toggleOn);
    }

    public String toString() {
        return "POICloseStatusIcon(icon=" + this.icon + ", toggleOn=" + this.toggleOn + ")";
    }
}
