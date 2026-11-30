package com.go.disney.disneycruise.common.adapter;

import kotlin.Metadata;

/* JADX INFO: compiled from: OperatingHoursTextRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/OperatingHoursTextRM;", "Lcom/go/disney/disneycruise/common/adapter/TimeTextRM;", "", "getViewType", "()I", "", "endTime", "Ljava/lang/String;", "getEndTime", "()Ljava/lang/String;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperatingHoursTextRM extends TimeTextRM {
    private final String endTime;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 114;
    }

    public final String getEndTime() {
        return this.endTime;
    }
}
