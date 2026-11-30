package com.disney.wdpro.paymentsui.fragments;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PaymentCompactFragment$buildGiftCardLineItem$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    PaymentCompactFragment$buildGiftCardLineItem$2$1(Object obj) {
        super(0, obj, PaymentCompactFragment.class, "unReviewOrShowWallet", "unReviewOrShowWallet()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m22invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m22invoke() {
        ((PaymentCompactFragment) ((CallableReference) this).receiver).unReviewOrShowWallet();
    }
}
