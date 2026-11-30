package com.disney.native_wallet;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final /* synthetic */ class AddToWalletButton$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    AddToWalletButton$1$1$1(Object obj) {
        super(0, obj, AddToWalletButton.class, "onTap", "onTap()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m130invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m130invoke() {
        ((AddToWalletButton) ((CallableReference) this).receiver).onTap();
    }
}
