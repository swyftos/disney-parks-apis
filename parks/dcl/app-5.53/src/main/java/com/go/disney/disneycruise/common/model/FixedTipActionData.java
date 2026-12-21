package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TipSelectorActionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/common/model/FixedTipActionData;", "Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "fixedAmountIndex", "Lcom/go/disney/disneycruise/common/model/FixedAmountIndex;", "<init>", "(Lcom/go/disney/disneycruise/common/model/FixedAmountIndex;)V", "getFixedAmountIndex", "()Lcom/go/disney/disneycruise/common/model/FixedAmountIndex;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FixedTipActionData extends TipSelectorActionModel {
    private final FixedAmountIndex fixedAmountIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedTipActionData(FixedAmountIndex fixedAmountIndex) {
        super(null, false, null, 7, null);
        Intrinsics.checkNotNullParameter(fixedAmountIndex, "fixedAmountIndex");
        this.fixedAmountIndex = fixedAmountIndex;
    }

    public final FixedAmountIndex getFixedAmountIndex() {
        return this.fixedAmountIndex;
    }
}
