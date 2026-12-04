package com.braze.storage;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15299b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(A0.f.a aVar, Ca.e eVar) {
        super(2, eVar);
        this.f15299b = aVar;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        t tVar = new t(this.f15299b, eVar);
        tVar.f15298a = obj;
        return tVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        t tVar = new t(this.f15299b, (Ca.e) obj2);
        tVar.f15298a = (A0.c) obj;
        return tVar.invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        ((A0.c) this.f15298a).j(this.f15299b);
        return G.a;
    }
}
