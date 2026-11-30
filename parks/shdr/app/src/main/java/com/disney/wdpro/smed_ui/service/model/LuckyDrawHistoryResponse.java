package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawHistoryResponse;", "Lcom/disney/wdpro/smed_ui/service/model/LucyDrawBaseResponse;", "Ljava/io/Serializable;", "data", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawHistoryData;", "<init>", "(Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawHistoryData;)V", "getData", "()Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawHistoryData;", "setData", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LuckyDrawHistoryResponse extends LucyDrawBaseResponse implements Serializable {
    private LuckyDrawHistoryData data;

    public LuckyDrawHistoryResponse(LuckyDrawHistoryData luckyDrawHistoryData) {
        super(null, null, null, 7, null);
        this.data = luckyDrawHistoryData;
    }

    public static /* synthetic */ LuckyDrawHistoryResponse copy$default(LuckyDrawHistoryResponse luckyDrawHistoryResponse, LuckyDrawHistoryData luckyDrawHistoryData, int i, Object obj) {
        if ((i & 1) != 0) {
            luckyDrawHistoryData = luckyDrawHistoryResponse.data;
        }
        return luckyDrawHistoryResponse.copy(luckyDrawHistoryData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LuckyDrawHistoryData getData() {
        return this.data;
    }

    public final LuckyDrawHistoryResponse copy(LuckyDrawHistoryData data) {
        return new LuckyDrawHistoryResponse(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LuckyDrawHistoryResponse) && Intrinsics.areEqual(this.data, ((LuckyDrawHistoryResponse) other).data);
    }

    public final LuckyDrawHistoryData getData() {
        return this.data;
    }

    public int hashCode() {
        LuckyDrawHistoryData luckyDrawHistoryData = this.data;
        if (luckyDrawHistoryData == null) {
            return 0;
        }
        return luckyDrawHistoryData.hashCode();
    }

    public final void setData(LuckyDrawHistoryData luckyDrawHistoryData) {
        this.data = luckyDrawHistoryData;
    }

    public String toString() {
        return "LuckyDrawHistoryResponse(data=" + this.data + ")";
    }
}
