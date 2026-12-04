package com.braze.managers;

import Xa.J;
import com.braze.storage.n3;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i1 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j1 f14620b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(j1 j1Var, Ca.e eVar) {
        super(2, eVar);
        this.f14620b = j1Var;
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

    public final Ca.e create(Object obj, Ca.e eVar) {
        i1 i1Var = new i1(this.f14620b, eVar);
        i1Var.f14619a = obj;
        return i1Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        i1 i1Var = new i1(this.f14620b, (Ca.e) obj2);
        i1Var.f14619a = (J) obj;
        return i1Var.invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        za.s.b(obj);
        J j5 = (J) this.f14619a;
        try {
            if (this.f14620b.d().f15123a.b() == 0) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger, (Object) j5, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.M0
                    public final Object invoke() {
                        return com.braze.managers.i1.a();
                    }
                }, 6, (Object) null);
                n3 n3VarD = this.f14620b.d();
                n3VarD.getClass();
                Xa.g.f((Ca.i) null, new com.braze.storage.a(n3VarD, null), 1, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) j5, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.N0
                    public final Object invoke() {
                        return com.braze.managers.i1.b();
                    }
                }, 7, (Object) null);
            }
            com.braze.storage.v0 v0Var = this.f14620b.f14654m;
            if (v0Var == null) {
                kotlin.jvm.internal.t.w("deviceCache");
                v0Var = null;
            }
            if (v0Var.f15123a.b() == 0) {
                BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger2, (Object) j5, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.O0
                    public final Object invoke() {
                        return com.braze.managers.i1.c();
                    }
                }, 6, (Object) null);
                com.braze.storage.v0 v0Var2 = this.f14620b.f14654m;
                if (v0Var2 == null) {
                    kotlin.jvm.internal.t.w("deviceCache");
                    v0Var2 = null;
                }
                v0Var2.getClass();
                Xa.g.f((Ca.i) null, new com.braze.storage.a(v0Var2, null), 1, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger2, (Object) j5, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.P0
                    public final Object invoke() {
                        return com.braze.managers.i1.d();
                    }
                }, 7, (Object) null);
            }
            this.f14620b.f14640F.g();
            this.f14620b.f14655n.c();
            this.f14620b.f14660s.m();
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j5, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: M2.Q0
                public final Object invoke() {
                    return com.braze.managers.i1.e();
                }
            }, 4, (Object) null);
        }
        try {
            this.f14620b.f14659r.f();
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j5, BrazeLogger.Priority.W, (Throwable) e6, false, new Ka.a() { // from class: M2.R0
                public final Object invoke() {
                    return com.braze.managers.i1.f();
                }
            }, 4, (Object) null);
        }
        return G.a;
    }
}
