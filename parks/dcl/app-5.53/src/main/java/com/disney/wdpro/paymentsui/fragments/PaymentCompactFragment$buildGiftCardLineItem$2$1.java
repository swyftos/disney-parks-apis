package com.disney.wdpro.paymentsui.fragments;

import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: PaymentCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class PaymentCompactFragment$buildGiftCardLineItem$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    PaymentCompactFragment$buildGiftCardLineItem$2$1(Object obj) {
        super(0, obj, PaymentCompactFragment.class, "unReviewOrShowWallet", "unReviewOrShowWallet()V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws UninitializedPropertyAccessException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws UninitializedPropertyAccessException {
        ((PaymentCompactFragment) this.receiver).unReviewOrShowWallet();
    }
}
