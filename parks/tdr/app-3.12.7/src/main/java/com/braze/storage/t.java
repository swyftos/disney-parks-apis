package com.braze.storage;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24777b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z0.f.a aVar, Ca.e eVar) {
        super(2, eVar);
        this.f24777b = aVar;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        t tVar = new t(this.f24777b, eVar);
        tVar.f24776a = obj;
        return tVar;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        t tVar = new t(this.f24777b, (Ca.e) obj2);
        tVar.f24776a = (p327z0.c) obj;
        return tVar.invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        ((p327z0.c) this.f24776a).j(this.f24777b);
        return G.f62060a;
    }
}
