package com.braze.managers;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y extends SuspendLambda implements Function1 {
    public final /* synthetic */ b0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var, Continuation continuation) {
        super(1, continuation);
        this.a = b0Var;
    }

    public static final String a() {
        return "Ending subscription on a delay";
    }

    public final Continuation create(Continuation continuation) {
        return new y(this.a, continuation);
    }

    public final Object invoke(Object obj) {
        return new y(this.a, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this.a, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.y7
            public final Object invoke() {
                return com.braze.managers.y.a();
            }
        }, 7, (Object) null);
        this.a.a();
        return Unit.INSTANCE;
    }
}
