package com.braze.managers;

import com.braze.support.BrazeLogger;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c0 extends p144kotlin.coroutines.jvm.internal.l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f24055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24056b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(g0 g0Var, long j10, Ca.e eVar) {
        super(1, eVar);
        this.f24055a = g0Var;
        this.f24056b = j10;
    }

    public static final String a(long j10) {
        return "TTL of " + j10 + " expired, reconnecting";
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Ca.e eVar) {
        return new c0(this.f24055a, this.f24056b, eVar);
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        return new c0(this.f24055a, this.f24056b, (Ca.e) obj).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        g0 g0Var = this.f24055a;
        final long j10 = this.f24056b;
        BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.Q
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.c0.a(j10);
            }
        }, 7, (Object) null);
        ((com.braze.communication.dust.i) this.f24055a.f24074c).b();
        this.f24055a.a(false);
        return G.f62060a;
    }
}
