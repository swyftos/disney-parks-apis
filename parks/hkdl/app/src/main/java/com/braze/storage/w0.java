package com.braze.storage;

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
public final class w0 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ x0 c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(Function0 function0, x0 x0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.b = function0;
        this.c = x0Var;
        this.d = str;
    }

    public static final String a(String str) {
        return "Failed to " + str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        w0 w0Var = new w0(this.b, this.c, this.d, continuation);
        w0Var.a = obj;
        return w0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.a;
        try {
            this.b.invoke();
        } catch (Exception e) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.E;
            final String str = this.d;
            BrazeLogger.brazelog$default(brazeLogger, (Object) p0Var, priority, (Throwable) e, false, new Function0() { // from class: vf.q5
                public final Object invoke() {
                    return com.braze.storage.w0.a(str);
                }
            }, 4, (Object) null);
            this.c.a(e);
        }
        return Unit.INSTANCE;
    }
}
