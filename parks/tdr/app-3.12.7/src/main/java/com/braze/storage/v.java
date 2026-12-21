package com.braze.storage;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24793a;

    public v(Ca.e eVar) {
        super(2, eVar);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        v vVar = new v(eVar);
        vVar.f24793a = obj;
        return vVar;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        v vVar = new v((Ca.e) obj2);
        vVar.f24793a = (p327z0.c) obj;
        return vVar.invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        ((p327z0.c) this.f24793a).g();
        return G.f62060a;
    }
}
