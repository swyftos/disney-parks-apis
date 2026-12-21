package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.TipSelectorViewState;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TipSelectorViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "tipSelectorViewState", "", "tipSelectorRootContentDescription", "otherAmountContentDescription", "<init>", "(Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "getTipSelectorViewState", "()Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "setTipSelectorViewState", "(Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;)V", "Ljava/lang/String;", "getTipSelectorRootContentDescription", "setTipSelectorRootContentDescription", "(Ljava/lang/String;)V", "getOtherAmountContentDescription", "setOtherAmountContentDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class TipSelectorViewRM implements RecyclerViewType, Serializable {
    private String otherAmountContentDescription;
    private String tipSelectorRootContentDescription;
    private TipSelectorViewState tipSelectorViewState;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipSelectorViewRM)) {
            return false;
        }
        TipSelectorViewRM tipSelectorViewRM = (TipSelectorViewRM) other;
        return Intrinsics.areEqual(this.tipSelectorViewState, tipSelectorViewRM.tipSelectorViewState) && Intrinsics.areEqual(this.tipSelectorRootContentDescription, tipSelectorViewRM.tipSelectorRootContentDescription) && Intrinsics.areEqual(this.otherAmountContentDescription, tipSelectorViewRM.otherAmountContentDescription);
    }

    public int getViewType() {
        return 145;
    }

    public int hashCode() {
        int iHashCode = this.tipSelectorViewState.hashCode() * 31;
        String str = this.tipSelectorRootContentDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.otherAmountContentDescription;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TipSelectorViewRM(tipSelectorViewState=" + this.tipSelectorViewState + ", tipSelectorRootContentDescription=" + this.tipSelectorRootContentDescription + ", otherAmountContentDescription=" + this.otherAmountContentDescription + ')';
    }

    public TipSelectorViewRM(TipSelectorViewState tipSelectorViewState, String str, String str2) {
        Intrinsics.checkNotNullParameter(tipSelectorViewState, "tipSelectorViewState");
        this.tipSelectorViewState = tipSelectorViewState;
        this.tipSelectorRootContentDescription = str;
        this.otherAmountContentDescription = str2;
    }

    public final TipSelectorViewState getTipSelectorViewState() {
        return this.tipSelectorViewState;
    }

    public final String getTipSelectorRootContentDescription() {
        return this.tipSelectorRootContentDescription;
    }

    public final String getOtherAmountContentDescription() {
        return this.otherAmountContentDescription;
    }
}
