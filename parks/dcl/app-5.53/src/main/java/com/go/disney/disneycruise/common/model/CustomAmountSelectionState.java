package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TipSelectorViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0006\u0010\u000f\"\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/model/CustomAmountSelectionState;", "Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "", "otherAmountText", "", "isOtherAmountFocused", "isOtherAmountConfirmed", "<init>", "(Ljava/lang/String;ZZ)V", "Ljava/lang/String;", "getOtherAmountText", "()Ljava/lang/String;", "setOtherAmountText", "(Ljava/lang/String;)V", "Z", "()Z", "setOtherAmountFocused", "(Z)V", "setOtherAmountConfirmed", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CustomAmountSelectionState extends TipSelectorViewState {
    private boolean isOtherAmountConfirmed;
    private boolean isOtherAmountFocused;
    private String otherAmountText;

    public CustomAmountSelectionState() {
        this(null, false, false, 7, null);
    }

    public /* synthetic */ CustomAmountSelectionState(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }

    public final String getOtherAmountText() {
        return this.otherAmountText;
    }

    /* JADX INFO: renamed from: isOtherAmountFocused, reason: from getter */
    public final boolean getIsOtherAmountFocused() {
        return this.isOtherAmountFocused;
    }

    /* JADX INFO: renamed from: isOtherAmountConfirmed, reason: from getter */
    public final boolean getIsOtherAmountConfirmed() {
        return this.isOtherAmountConfirmed;
    }

    public CustomAmountSelectionState(String str, boolean z, boolean z2) {
        super(null, 1, null);
        this.otherAmountText = str;
        this.isOtherAmountFocused = z;
        this.isOtherAmountConfirmed = z2;
    }
}
