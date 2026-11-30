package com.braze;

import com.braze.storage.u1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b0 extends SuspendLambda implements Function2 {
    public final /* synthetic */ BrazeUser a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(BrazeUser brazeUser, String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.a = brazeUser;
        this.b = str;
        this.c = obj;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.a, this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        u1 u1Var = this.a.userCache;
        String str = this.b;
        Object obj2 = this.c;
        synchronized (u1Var) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj2, "value");
            u1Var.a(str, obj2);
        }
        return Unit.INSTANCE;
    }
}
