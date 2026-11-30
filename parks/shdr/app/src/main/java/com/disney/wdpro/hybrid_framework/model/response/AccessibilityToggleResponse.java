package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/AccessibilityToggleResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "toggleOn", "", "<init>", "(Z)V", "getToggleOn", "()Z", "setToggleOn", "component1", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccessibilityToggleResponse extends HybridResponse {
    private boolean toggleOn;

    public AccessibilityToggleResponse(boolean z) {
        this.toggleOn = z;
    }

    public static /* synthetic */ AccessibilityToggleResponse copy$default(AccessibilityToggleResponse accessibilityToggleResponse, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = accessibilityToggleResponse.toggleOn;
        }
        return accessibilityToggleResponse.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getToggleOn() {
        return this.toggleOn;
    }

    public final AccessibilityToggleResponse copy(boolean toggleOn) {
        return new AccessibilityToggleResponse(toggleOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccessibilityToggleResponse) && this.toggleOn == ((AccessibilityToggleResponse) other).toggleOn;
    }

    public final boolean getToggleOn() {
        return this.toggleOn;
    }

    public int hashCode() {
        return Boolean.hashCode(this.toggleOn);
    }

    public final void setToggleOn(boolean z) {
        this.toggleOn = z;
    }

    public String toString() {
        return "AccessibilityToggleResponse(toggleOn=" + this.toggleOn + ")";
    }
}
