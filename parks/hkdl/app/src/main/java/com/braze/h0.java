package com.braze;

import com.braze.storage.u1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h0 extends SuspendLambda implements Function2 {
    public final /* synthetic */ BrazeUser a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(BrazeUser brazeUser, String str, Continuation continuation) {
        super(2, continuation);
        this.a = brazeUser;
        this.b = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.a, this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new h0(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        u1 u1Var = this.a.userCache;
        String str = this.b;
        synchronized (u1Var) {
            u1Var.c("home_city", str);
        }
        return Unit.INSTANCE;
    }
}
