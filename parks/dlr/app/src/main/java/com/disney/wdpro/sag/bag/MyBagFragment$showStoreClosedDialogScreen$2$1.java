package com.disney.wdpro.sag.bag;

import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class MyBagFragment$showStoreClosedDialogScreen$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    MyBagFragment$showStoreClosedDialogScreen$2$1(Object obj) {
        super(0, obj, MyBagFragment.class, "onBackPressed", "onBackPressed()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m107invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m107invoke() {
        ((MyBagFragment) ((CallableReference) this).receiver).onBackPressed();
    }
}
