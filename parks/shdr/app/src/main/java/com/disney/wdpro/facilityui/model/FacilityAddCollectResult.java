package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FacilityAddCollectResult;", "Lcom/disney/wdpro/facilityui/model/BaseFacilityResult;", "data", "Lcom/disney/wdpro/facilityui/model/FacilityAddCollectInfo;", "<init>", "(Lcom/disney/wdpro/facilityui/model/FacilityAddCollectInfo;)V", "getData", "()Lcom/disney/wdpro/facilityui/model/FacilityAddCollectInfo;", "setData", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacilityAddCollectResult extends BaseFacilityResult {
    private FacilityAddCollectInfo data;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityAddCollectResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FacilityAddCollectResult(FacilityAddCollectInfo facilityAddCollectInfo) {
        this.data = facilityAddCollectInfo;
    }

    public /* synthetic */ FacilityAddCollectResult(FacilityAddCollectInfo facilityAddCollectInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : facilityAddCollectInfo);
    }

    public static /* synthetic */ FacilityAddCollectResult copy$default(FacilityAddCollectResult facilityAddCollectResult, FacilityAddCollectInfo facilityAddCollectInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            facilityAddCollectInfo = facilityAddCollectResult.data;
        }
        return facilityAddCollectResult.copy(facilityAddCollectInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FacilityAddCollectInfo getData() {
        return this.data;
    }

    public final FacilityAddCollectResult copy(FacilityAddCollectInfo data) {
        return new FacilityAddCollectResult(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FacilityAddCollectResult) && Intrinsics.areEqual(this.data, ((FacilityAddCollectResult) other).data);
    }

    public final FacilityAddCollectInfo getData() {
        return this.data;
    }

    public int hashCode() {
        FacilityAddCollectInfo facilityAddCollectInfo = this.data;
        if (facilityAddCollectInfo == null) {
            return 0;
        }
        return facilityAddCollectInfo.hashCode();
    }

    public final void setData(FacilityAddCollectInfo facilityAddCollectInfo) {
        this.data = facilityAddCollectInfo;
    }

    @Override // com.disney.wdpro.facilityui.model.BaseFacilityResult
    public String toString() {
        return "FacilityAddCollectResult(data=" + this.data + ")";
    }
}
