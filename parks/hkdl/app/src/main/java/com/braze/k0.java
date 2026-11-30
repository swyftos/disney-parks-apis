package com.braze;

import com.braze.storage.u1;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k0 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ BrazeUser b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(BrazeUser brazeUser, String str, Continuation continuation) {
        super(2, continuation);
        this.b = brazeUser;
        this.c = str;
    }

    public static final String a(String str) {
        return "Successfully set LINE ID: " + str + ".";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.b, this.c, continuation);
        k0Var.a = obj;
        return k0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        p0 p0Var = (p0) this.a;
        u1 u1Var = this.b.userCache;
        String str = this.c;
        synchronized (u1Var) {
            u1Var.c("native_line_id", str);
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        final String str2 = this.c;
        BrazeLogger.brazelog$default(brazeLogger, (Object) p0Var, priority, (Throwable) null, false, new Function0() { // from class: we.a8
            public final Object invoke() {
                return com.braze.k0.a(str2);
            }
        }, 6, (Object) null);
        return Unit.INSTANCE;
    }
}
