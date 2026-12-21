package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.MusterDrillCardViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillCardRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "musterDrillCardViewState", "Lcom/go/disney/disneycruise/common/model/MusterDrillCardViewState;", "<init>", "(Lcom/go/disney/disneycruise/common/model/MusterDrillCardViewState;)V", "getMusterDrillCardViewState", "()Lcom/go/disney/disneycruise/common/model/MusterDrillCardViewState;", "getViewType", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MusterDrillCardRM implements RecyclerViewType {
    private final MusterDrillCardViewState musterDrillCardViewState;

    public int getViewType() {
        return 132;
    }

    public MusterDrillCardRM(MusterDrillCardViewState musterDrillCardViewState) {
        Intrinsics.checkNotNullParameter(musterDrillCardViewState, "musterDrillCardViewState");
        this.musterDrillCardViewState = musterDrillCardViewState;
    }

    public final MusterDrillCardViewState getMusterDrillCardViewState() {
        return this.musterDrillCardViewState;
    }
}
