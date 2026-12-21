package com.braze.storage;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m0 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24697c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(z0.f.a aVar, Object obj, Ca.e eVar) {
        super(2, eVar);
        this.f24696b = aVar;
        this.f24697c = obj;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        m0 m0Var = new m0(this.f24696b, this.f24697c, eVar);
        m0Var.f24695a = obj;
        return m0Var;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((m0) create((p327z0.c) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        ((p327z0.c) this.f24695a).k(this.f24696b, this.f24697c);
        return G.f62060a;
    }
}
