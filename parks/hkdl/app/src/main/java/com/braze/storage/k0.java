package com.braze.storage;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k0 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ g5.f.a b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(g5.f.a aVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.b = aVar;
        this.c = obj;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.b, this.c, continuation);
        k0Var.a = obj;
        return k0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((g5.c) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ((g5.c) this.a).k(this.b, this.c);
        return Unit.INSTANCE;
    }
}
