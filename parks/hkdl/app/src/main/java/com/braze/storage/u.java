package com.braze.storage;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;

    public u(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object obj, Continuation continuation) {
        u uVar = new u(continuation);
        uVar.a = obj;
        return uVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        u uVar = new u((Continuation) obj2);
        uVar.a = (g5.c) obj;
        return uVar.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ((g5.c) this.a).g();
        return Unit.INSTANCE;
    }
}
