package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/CloseButtonStatusData;", "", "hidden", "", "<init>", "(Ljava/lang/Boolean;)V", "getHidden", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", UIProperty.action_type_copy, "(Ljava/lang/Boolean;)Lcom/disney/wdpro/hybrid_framework/model/response/CloseButtonStatusData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CloseButtonStatusData {
    private final Boolean hidden;

    public CloseButtonStatusData(Boolean bool) {
        this.hidden = bool;
    }

    public static /* synthetic */ CloseButtonStatusData copy$default(CloseButtonStatusData closeButtonStatusData, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = closeButtonStatusData.hidden;
        }
        return closeButtonStatusData.copy(bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    public final CloseButtonStatusData copy(Boolean hidden) {
        return new CloseButtonStatusData(hidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CloseButtonStatusData) && Intrinsics.areEqual(this.hidden, ((CloseButtonStatusData) other).hidden);
    }

    public final Boolean getHidden() {
        return this.hidden;
    }

    public int hashCode() {
        Boolean bool = this.hidden;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return "CloseButtonStatusData(hidden=" + this.hidden + ")";
    }
}
