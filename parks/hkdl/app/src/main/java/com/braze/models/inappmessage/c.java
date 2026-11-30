package com.braze.models.inappmessage;

import com.braze.managers.h0;
import com.braze.managers.q;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c extends SuspendLambda implements Function2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ InAppMessageBase b;
    public final /* synthetic */ h0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, InAppMessageBase inAppMessageBase, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.a = str;
        this.b = inAppMessageBase;
        this.c = h0Var;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.a, this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.braze.models.k kVarM = com.braze.models.outgoing.event.b.g.m(this.a, this.b.getMessageExtras());
        if (kVarM != null) {
            ((q) this.c).a(kVarM);
        }
        return Unit.INSTANCE;
    }
}
