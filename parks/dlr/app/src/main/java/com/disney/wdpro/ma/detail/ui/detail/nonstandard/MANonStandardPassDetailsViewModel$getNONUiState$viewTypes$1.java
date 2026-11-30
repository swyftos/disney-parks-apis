package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
final /* synthetic */ class MANonStandardPassDetailsViewModel$getNONUiState$viewTypes$1 extends FunctionReferenceImpl implements Function0<Unit> {
    MANonStandardPassDetailsViewModel$getNONUiState$viewTypes$1(Object obj) {
        super(0, obj, MANonStandardPassDetailsViewModel.class, "onRedeemCtaClicked", "onRedeemCtaClicked()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m114invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m114invoke() {
        ((MANonStandardPassDetailsViewModel) ((CallableReference) this).receiver).onRedeemCtaClicked();
    }
}
