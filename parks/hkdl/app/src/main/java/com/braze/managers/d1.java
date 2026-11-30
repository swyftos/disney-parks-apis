package com.braze.managers;

import com.braze.storage.u1;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ e1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.b = e1Var;
    }

    public static final String a() {
        return "User cache was locked, waiting.";
    }

    public static final String b() {
        return "User cache notified. Continuing UserDependencyManager shutdown";
    }

    public static final String c() {
        return "Device cache was locked, waiting.";
    }

    public static final String d() {
        return "Device cache notified. Continuing UserDependencyManager shutdown";
    }

    public static final String e() {
        return "Exception while shutting down dispatch manager. Continuing.";
    }

    public static final String f() {
        return "Exception while stopping data sync. Continuing.";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        d1 d1Var = new d1(this.b, continuation);
        d1Var.a = obj;
        return d1Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        d1 d1Var = new d1(this.b, (Continuation) obj2);
        d1Var.a = (kotlinx.coroutines.p0) obj;
        return d1Var.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.a;
        try {
            if (this.b.d().a.c() == 0) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger, (Object) p0Var, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.r1
                    public final Object invoke() {
                        return com.braze.managers.d1.a();
                    }
                }, 6, (Object) null);
                u1 u1VarD = this.b.d();
                u1VarD.getClass();
                kotlinx.coroutines.i.f((CoroutineContext) null, new com.braze.storage.a(u1VarD, null), 1, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) p0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.s1
                    public final Object invoke() {
                        return com.braze.managers.d1.b();
                    }
                }, 7, (Object) null);
            }
            com.braze.storage.s0 s0Var = this.b.l;
            if (s0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceCache");
                s0Var = null;
            }
            if (s0Var.a.c() == 0) {
                BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger2, (Object) p0Var, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.t1
                    public final Object invoke() {
                        return com.braze.managers.d1.c();
                    }
                }, 6, (Object) null);
                com.braze.storage.s0 s0Var2 = this.b.l;
                if (s0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceCache");
                    s0Var2 = null;
                }
                s0Var2.getClass();
                kotlinx.coroutines.i.f((CoroutineContext) null, new com.braze.storage.a(s0Var2, null), 1, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger2, (Object) p0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.u1
                    public final Object invoke() {
                        return com.braze.managers.d1.d();
                    }
                }, 7, (Object) null);
            }
            this.b.E.g();
            this.b.m.c();
            this.b.r.l();
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) p0Var, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: ff.v1
                public final Object invoke() {
                    return com.braze.managers.d1.e();
                }
            }, 4, (Object) null);
        }
        try {
            this.b.q.f();
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) p0Var, BrazeLogger.Priority.W, (Throwable) e2, false, new Function0() { // from class: ff.w1
                public final Object invoke() {
                    return com.braze.managers.d1.f();
                }
            }, 4, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
