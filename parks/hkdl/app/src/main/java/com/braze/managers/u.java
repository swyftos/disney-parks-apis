package com.braze.managers;

import com.braze.Braze;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ v b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, Continuation continuation) {
        super(2, continuation);
        this.b = vVar;
    }

    public static final String a() {
        return "Requesting data flush on internal session close flush timer.";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new u(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = v.n;
            this.a = 1;
            if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v.m, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.b7
            public final Object invoke() {
                return com.braze.managers.u.a();
            }
        }, 14, (Object) null);
        Braze.INSTANCE.getInstance(this.b.a).requestImmediateDataFlush();
        return Unit.INSTANCE;
    }
}
