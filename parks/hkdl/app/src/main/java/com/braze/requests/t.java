package com.braze.requests;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t extends SuspendLambda implements Function2 {
    public final /* synthetic */ u a;
    public final /* synthetic */ com.braze.requests.framework.h b;
    public final /* synthetic */ com.braze.requests.framework.c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, com.braze.requests.framework.h hVar, com.braze.requests.framework.c cVar, Continuation continuation) {
        super(2, continuation);
        this.a = uVar;
        this.b = hVar;
        this.c = cVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.a, this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        u uVar = this.a;
        new d(this.b, uVar.a, uVar.b, uVar.c, uVar.f, uVar.d, uVar.e, uVar.g, this.c).c();
        return Unit.INSTANCE;
    }
}
