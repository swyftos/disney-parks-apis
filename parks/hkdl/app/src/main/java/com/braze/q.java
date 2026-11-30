package com.braze;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Braze d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z, boolean z2, boolean z3, Braze braze, Function0 function0, Function0 function1, Continuation continuation) {
        super(2, continuation);
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = braze;
        this.e = function0;
        this.f = function1;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.a, this.b, this.c, this.d, this.e, this.f, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.i.f((CoroutineContext) null, new p(this.a, this.b, this.c, this.d, this.e, this.f, null), 1, (Object) null);
        return Unit.INSTANCE;
    }
}
