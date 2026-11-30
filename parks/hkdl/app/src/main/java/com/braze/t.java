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
public final class t extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Braze e;
    public final /* synthetic */ Function2 f;
    public final /* synthetic */ Function0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z, Object obj, boolean z2, boolean z3, Braze braze, Function2 function2, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.a = z;
        this.b = obj;
        this.c = z2;
        this.d = z3;
        this.e = braze;
        this.f = function2;
        this.g = function0;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.a, this.b, this.c, this.d, this.e, this.f, this.g, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.a && Braze.INSTANCE.isDisabled()) {
            return this.b;
        }
        return (this.c && Braze.INSTANCE.isDelayedInitializationEnabled()) ? this.b : kotlinx.coroutines.i.f((CoroutineContext) null, new s(this.d, this.e, this.b, this.f, this.g, null), 1, (Object) null);
    }
}
