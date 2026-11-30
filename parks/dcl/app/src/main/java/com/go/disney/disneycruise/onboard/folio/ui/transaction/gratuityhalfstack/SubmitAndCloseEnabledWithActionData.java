package com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HalfStackFooterViewState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/SubmitAndCloseEnabledWithActionData;", "Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/HalfStackFooterViewState;", "primaryButtonActionData", "", "<init>", "(Ljava/lang/Object;)V", "getPrimaryButtonActionData", "()Ljava/lang/Object;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubmitAndCloseEnabledWithActionData extends HalfStackFooterViewState {
    private final Object primaryButtonActionData;

    public final Object getPrimaryButtonActionData() {
        return this.primaryButtonActionData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubmitAndCloseEnabledWithActionData(Object primaryButtonActionData) {
        super(null);
        Intrinsics.checkNotNullParameter(primaryButtonActionData, "primaryButtonActionData");
        this.primaryButtonActionData = primaryButtonActionData;
    }
}
