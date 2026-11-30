package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/HybridVisibilityData;", "", "hidden", "", "<init>", "(Z)V", "getHidden", "()Z", "component1", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HybridVisibilityData {
    private final boolean hidden;

    public HybridVisibilityData(boolean z) {
        this.hidden = z;
    }

    public static /* synthetic */ HybridVisibilityData copy$default(HybridVisibilityData hybridVisibilityData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = hybridVisibilityData.hidden;
        }
        return hybridVisibilityData.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHidden() {
        return this.hidden;
    }

    public final HybridVisibilityData copy(boolean hidden) {
        return new HybridVisibilityData(hidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HybridVisibilityData) && this.hidden == ((HybridVisibilityData) other).hidden;
    }

    public final boolean getHidden() {
        return this.hidden;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hidden);
    }

    public String toString() {
        return "HybridVisibilityData(hidden=" + this.hidden + ")";
    }
}
