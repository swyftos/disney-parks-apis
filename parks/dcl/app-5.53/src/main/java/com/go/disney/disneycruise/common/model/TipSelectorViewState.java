package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.FixedTipAreaViewRM;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TipSelectorViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0019\b\u0004\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "", "fixedTipAreaRMs", "", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewRM;", "<init>", "(Ljava/util/List;)V", "getFixedTipAreaRMs", "()Ljava/util/List;", "setFixedTipAreaRMs", "Lcom/go/disney/disneycruise/common/model/CustomAmountSelectionState;", "Lcom/go/disney/disneycruise/common/model/FixedAmountSelectionState;", "Lcom/go/disney/disneycruise/common/model/NoAmountSelectionState;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class TipSelectorViewState {
    private List<FixedTipAreaViewRM> fixedTipAreaRMs;

    public /* synthetic */ TipSelectorViewState(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    private TipSelectorViewState(List<FixedTipAreaViewRM> list) {
        this.fixedTipAreaRMs = list;
    }

    public /* synthetic */ TipSelectorViewState(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, null);
    }

    public final List<FixedTipAreaViewRM> getFixedTipAreaRMs() {
        return this.fixedTipAreaRMs;
    }

    public final void setFixedTipAreaRMs(List<FixedTipAreaViewRM> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fixedTipAreaRMs = list;
    }
}
