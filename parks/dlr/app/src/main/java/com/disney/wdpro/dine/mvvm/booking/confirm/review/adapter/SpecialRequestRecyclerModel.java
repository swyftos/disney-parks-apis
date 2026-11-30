package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "appliedRequests", "<init>", "(I)V", "getViewType", "()I", "I", "getAppliedRequests", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialRequestRecyclerModel implements g {
    private final int appliedRequests;

    public SpecialRequestRecyclerModel(int i) {
        this.appliedRequests = i;
    }

    public final int getAppliedRequests() {
        return this.appliedRequests;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 106;
    }
}
