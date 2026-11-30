package com.disney.native_wallet;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class AddToWalletButton$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    AddToWalletButton$1$1$1(Object obj) {
        super(0, obj, AddToWalletButton.class, "onTap", "onTap()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m234invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m234invoke() {
        ((AddToWalletButton) ((CallableReference) this).receiver).onTap();
    }
}
