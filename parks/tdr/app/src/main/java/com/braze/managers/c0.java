package com.braze.managers;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c0 extends kotlin.coroutines.jvm.internal.l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f14577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f14578b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(g0 g0Var, long j5, Ca.e eVar) {
        super(1, eVar);
        this.f14577a = g0Var;
        this.f14578b = j5;
    }

    public static final String a(long j5) {
        return "TTL of " + j5 + " expired, reconnecting";
    }

    public final Ca.e create(Ca.e eVar) {
        return new c0(this.f14577a, this.f14578b, eVar);
    }

    public final Object invoke(Object obj) {
        return new c0(this.f14577a, this.f14578b, (Ca.e) obj).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        za.s.b(obj);
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        g0 g0Var = this.f14577a;
        final long j5 = this.f14578b;
        BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.Q
            public final Object invoke() {
                return com.braze.managers.c0.a(j5);
            }
        }, 7, (Object) null);
        ((com.braze.communication.dust.i) this.f14577a.f14596c).b();
        this.f14577a.a(false);
        return G.a;
    }
}
