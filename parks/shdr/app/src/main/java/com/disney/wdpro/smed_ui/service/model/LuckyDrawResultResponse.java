package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawResultResponse;", "Lcom/disney/wdpro/smed_ui/service/model/LucyDrawBaseResponse;", "Ljava/io/Serializable;", "data", "Lcom/disney/wdpro/smed_ui/service/model/LuckyResultData;", "<init>", "(Lcom/disney/wdpro/smed_ui/service/model/LuckyResultData;)V", "getData", "()Lcom/disney/wdpro/smed_ui/service/model/LuckyResultData;", "setData", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LuckyDrawResultResponse extends LucyDrawBaseResponse implements Serializable {
    private LuckyResultData data;

    public LuckyDrawResultResponse(LuckyResultData luckyResultData) {
        super(null, null, null, 7, null);
        this.data = luckyResultData;
    }

    public static /* synthetic */ LuckyDrawResultResponse copy$default(LuckyDrawResultResponse luckyDrawResultResponse, LuckyResultData luckyResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            luckyResultData = luckyDrawResultResponse.data;
        }
        return luckyDrawResultResponse.copy(luckyResultData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LuckyResultData getData() {
        return this.data;
    }

    public final LuckyDrawResultResponse copy(LuckyResultData data) {
        return new LuckyDrawResultResponse(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LuckyDrawResultResponse) && Intrinsics.areEqual(this.data, ((LuckyDrawResultResponse) other).data);
    }

    public final LuckyResultData getData() {
        return this.data;
    }

    public int hashCode() {
        LuckyResultData luckyResultData = this.data;
        if (luckyResultData == null) {
            return 0;
        }
        return luckyResultData.hashCode();
    }

    public final void setData(LuckyResultData luckyResultData) {
        this.data = luckyResultData;
    }

    public String toString() {
        return "LuckyDrawResultResponse(data=" + this.data + ")";
    }
}
