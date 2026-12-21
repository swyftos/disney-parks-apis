package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ButtonsLayoutViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ButtonsLayoutViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "buttonStates", "", "Lcom/go/disney/disneycruise/common/model/RoundedButtonViewState;", "<init>", "(Ljava/util/List;)V", "getButtonStates", "()Ljava/util/List;", "getViewType", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ButtonsLayoutViewRM implements RecyclerViewType, Serializable {
    private final List<RoundedButtonViewState> buttonStates;

    public int getViewType() {
        return 127;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ButtonsLayoutViewRM(List<? extends RoundedButtonViewState> list) {
        Intrinsics.checkNotNullParameter(list, "buttonStates");
        this.buttonStates = list;
    }

    public final List<RoundedButtonViewState> getButtonStates() {
        return this.buttonStates;
    }
}
