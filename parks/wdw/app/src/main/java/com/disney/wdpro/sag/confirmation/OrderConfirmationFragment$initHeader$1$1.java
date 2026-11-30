package com.disney.wdpro.sag.confirmation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrderConfirmationFragment$initHeader$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrderConfirmationFragment$initHeader$1$1(Object obj) {
        super(0, obj, OrderConfirmationFragment.class, "exitScanAndGoFlow", "exitScanAndGoFlow()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m58invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m58invoke() {
        ((OrderConfirmationFragment) ((CallableReference) this).receiver).exitScanAndGoFlow();
    }
}
