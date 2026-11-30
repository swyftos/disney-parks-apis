package com.braze.storage;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ g5.f.a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(g5.f.a aVar, Continuation continuation) {
        super(2, continuation);
        this.b = aVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        s sVar = new s(this.b, continuation);
        sVar.a = obj;
        return sVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        s sVar = new s(this.b, (Continuation) obj2);
        sVar.a = (g5.c) obj;
        return sVar.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ((g5.c) this.a).j(this.b);
        return Unit.INSTANCE;
    }
}
