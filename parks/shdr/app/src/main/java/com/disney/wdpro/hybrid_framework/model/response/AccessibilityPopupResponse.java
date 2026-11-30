package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0012\u0010\u0002\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/AccessibilityPopupResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "nextStep", "", "<init>", "(Z)V", "component1", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccessibilityPopupResponse extends HybridResponse {

    @SerializedName("continue")
    private boolean nextStep;

    public AccessibilityPopupResponse(boolean z) {
        this.nextStep = z;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final boolean getNextStep() {
        return this.nextStep;
    }

    public static /* synthetic */ AccessibilityPopupResponse copy$default(AccessibilityPopupResponse accessibilityPopupResponse, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = accessibilityPopupResponse.nextStep;
        }
        return accessibilityPopupResponse.copy(z);
    }

    public final AccessibilityPopupResponse copy(boolean nextStep) {
        return new AccessibilityPopupResponse(nextStep);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccessibilityPopupResponse) && this.nextStep == ((AccessibilityPopupResponse) other).nextStep;
    }

    public int hashCode() {
        return Boolean.hashCode(this.nextStep);
    }

    public String toString() {
        return "AccessibilityPopupResponse(nextStep=" + this.nextStep + ")";
    }
}
