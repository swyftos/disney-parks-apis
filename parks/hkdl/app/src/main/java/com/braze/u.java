package com.braze;

import com.braze.coroutine.f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Braze f;
    public final /* synthetic */ Function2 g;
    public final /* synthetic */ Function0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(boolean z, Object obj, boolean z2, boolean z3, Braze braze, Function2 function2, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.b = z;
        this.c = obj;
        this.d = z2;
        this.e = z3;
        this.f = braze;
        this.g = function2;
        this.h = function0;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.b, this.c, this.d, this.e, this.f, this.g, this.h, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        w0 w0VarB = kotlinx.coroutines.i.b(f.a, (CoroutineContext) null, (r0) null, new t(this.b, this.c, this.d, this.e, this.f, this.g, this.h, null), 3, (Object) null);
        this.a = 1;
        Object objAwait = w0VarB.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
