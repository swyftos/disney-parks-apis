package com.braze.managers;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final /* synthetic */ class a0 extends FunctionReferenceImpl implements Function1 {
    public a0(b0 b0Var) {
        super(1, b0Var, b0.class, "ingestDustMessages", "ingestDustMessages(Lcom/braze/models/dust/IDustMessage;)V", 0);
    }

    public final Object invoke(Object obj) {
        com.braze.models.dust.e eVar = (com.braze.models.dust.e) obj;
        Intrinsics.checkNotNullParameter(eVar, "p0");
        ((b0) ((CallableReference) this).receiver).a(eVar);
        return Unit.INSTANCE;
    }
}
