package com.go.disney.disneycruise.onboard.folio.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.LabelViewRM;
import com.go.disney.disneycruise.common.model.TipSelectorViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GratuityHalfStackContentState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentState;", "", "autoGratuityRM", "Lcom/go/disney/disneycruise/common/adapter/LabelViewRM;", "additionalGratuityRM", "totalRM", "tipSelectorViewState", "Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/LabelViewRM;Lcom/go/disney/disneycruise/common/adapter/LabelViewRM;Lcom/go/disney/disneycruise/common/adapter/LabelViewRM;Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;)V", "getAutoGratuityRM", "()Lcom/go/disney/disneycruise/common/adapter/LabelViewRM;", "setAutoGratuityRM", "(Lcom/go/disney/disneycruise/common/adapter/LabelViewRM;)V", "getAdditionalGratuityRM", "setAdditionalGratuityRM", "getTotalRM", "setTotalRM", "getTipSelectorViewState", "()Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "setTipSelectorViewState", "(Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GratuityHalfStackContentState {
    private LabelViewRM additionalGratuityRM;
    private LabelViewRM autoGratuityRM;
    private TipSelectorViewState tipSelectorViewState;
    private LabelViewRM totalRM;

    public static /* synthetic */ GratuityHalfStackContentState copy$default(GratuityHalfStackContentState gratuityHalfStackContentState, LabelViewRM labelViewRM, LabelViewRM labelViewRM2, LabelViewRM labelViewRM3, TipSelectorViewState tipSelectorViewState, int i, Object obj) {
        if ((i & 1) != 0) {
            labelViewRM = gratuityHalfStackContentState.autoGratuityRM;
        }
        if ((i & 2) != 0) {
            labelViewRM2 = gratuityHalfStackContentState.additionalGratuityRM;
        }
        if ((i & 4) != 0) {
            labelViewRM3 = gratuityHalfStackContentState.totalRM;
        }
        if ((i & 8) != 0) {
            tipSelectorViewState = gratuityHalfStackContentState.tipSelectorViewState;
        }
        return gratuityHalfStackContentState.copy(labelViewRM, labelViewRM2, labelViewRM3, tipSelectorViewState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LabelViewRM getAutoGratuityRM() {
        return this.autoGratuityRM;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LabelViewRM getAdditionalGratuityRM() {
        return this.additionalGratuityRM;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LabelViewRM getTotalRM() {
        return this.totalRM;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TipSelectorViewState getTipSelectorViewState() {
        return this.tipSelectorViewState;
    }

    public final GratuityHalfStackContentState copy(LabelViewRM autoGratuityRM, LabelViewRM additionalGratuityRM, LabelViewRM totalRM, TipSelectorViewState tipSelectorViewState) {
        Intrinsics.checkNotNullParameter(tipSelectorViewState, "tipSelectorViewState");
        return new GratuityHalfStackContentState(autoGratuityRM, additionalGratuityRM, totalRM, tipSelectorViewState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GratuityHalfStackContentState)) {
            return false;
        }
        GratuityHalfStackContentState gratuityHalfStackContentState = (GratuityHalfStackContentState) other;
        return Intrinsics.areEqual(this.autoGratuityRM, gratuityHalfStackContentState.autoGratuityRM) && Intrinsics.areEqual(this.additionalGratuityRM, gratuityHalfStackContentState.additionalGratuityRM) && Intrinsics.areEqual(this.totalRM, gratuityHalfStackContentState.totalRM) && Intrinsics.areEqual(this.tipSelectorViewState, gratuityHalfStackContentState.tipSelectorViewState);
    }

    public int hashCode() {
        LabelViewRM labelViewRM = this.autoGratuityRM;
        int iHashCode = (labelViewRM == null ? 0 : labelViewRM.hashCode()) * 31;
        LabelViewRM labelViewRM2 = this.additionalGratuityRM;
        int iHashCode2 = (iHashCode + (labelViewRM2 == null ? 0 : labelViewRM2.hashCode())) * 31;
        LabelViewRM labelViewRM3 = this.totalRM;
        return ((iHashCode2 + (labelViewRM3 != null ? labelViewRM3.hashCode() : 0)) * 31) + this.tipSelectorViewState.hashCode();
    }

    public String toString() {
        return "GratuityHalfStackContentState(autoGratuityRM=" + this.autoGratuityRM + ", additionalGratuityRM=" + this.additionalGratuityRM + ", totalRM=" + this.totalRM + ", tipSelectorViewState=" + this.tipSelectorViewState + ")";
    }

    public GratuityHalfStackContentState(LabelViewRM labelViewRM, LabelViewRM labelViewRM2, LabelViewRM labelViewRM3, TipSelectorViewState tipSelectorViewState) {
        Intrinsics.checkNotNullParameter(tipSelectorViewState, "tipSelectorViewState");
        this.autoGratuityRM = labelViewRM;
        this.additionalGratuityRM = labelViewRM2;
        this.totalRM = labelViewRM3;
        this.tipSelectorViewState = tipSelectorViewState;
    }

    public /* synthetic */ GratuityHalfStackContentState(LabelViewRM labelViewRM, LabelViewRM labelViewRM2, LabelViewRM labelViewRM3, TipSelectorViewState tipSelectorViewState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : labelViewRM, (i & 2) != 0 ? null : labelViewRM2, (i & 4) != 0 ? null : labelViewRM3, tipSelectorViewState);
    }

    public final LabelViewRM getAutoGratuityRM() {
        return this.autoGratuityRM;
    }

    public final void setAutoGratuityRM(LabelViewRM labelViewRM) {
        this.autoGratuityRM = labelViewRM;
    }

    public final LabelViewRM getAdditionalGratuityRM() {
        return this.additionalGratuityRM;
    }

    public final void setAdditionalGratuityRM(LabelViewRM labelViewRM) {
        this.additionalGratuityRM = labelViewRM;
    }

    public final LabelViewRM getTotalRM() {
        return this.totalRM;
    }

    public final void setTotalRM(LabelViewRM labelViewRM) {
        this.totalRM = labelViewRM;
    }

    public final TipSelectorViewState getTipSelectorViewState() {
        return this.tipSelectorViewState;
    }

    public final void setTipSelectorViewState(TipSelectorViewState tipSelectorViewState) {
        Intrinsics.checkNotNullParameter(tipSelectorViewState, "<set-?>");
        this.tipSelectorViewState = tipSelectorViewState;
    }
}
