package com.braze.managers;

import com.braze.support.BrazeLogger;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b0 extends p144kotlin.coroutines.jvm.internal.l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f24049a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(g0 g0Var, Ca.e eVar) {
        super(1, eVar);
        this.f24049a = g0Var;
    }

    public static final String a() {
        return "DDR delay elapsed, reconnecting";
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Ca.e eVar) {
        return new b0(this.f24049a, eVar);
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        return new b0(this.f24049a, (Ca.e) obj).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this.f24049a, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.N
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.b0.a();
            }
        }, 7, (Object) null);
        this.f24049a.a(false);
        return G.f62060a;
    }
}
