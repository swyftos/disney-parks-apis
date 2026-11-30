package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\t\u001a\u0004\b\u0003\u0010\n\"\u0004\b\u000b\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "isChecked", "<init>", "(Z)V", "", "getViewType", "()I", "Z", "()Z", "setChecked", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestPoliciesRecyclerModel implements g {
    private boolean isChecked;

    public GuestPoliciesRecyclerModel(boolean z) {
        this.isChecked = z;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 105;
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }
}
