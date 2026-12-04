package com.braze.storage;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15315a;

    public v(Ca.e eVar) {
        super(2, eVar);
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        v vVar = new v(eVar);
        vVar.f15315a = obj;
        return vVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        v vVar = new v((Ca.e) obj2);
        vVar.f15315a = (A0.c) obj;
        return vVar.invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        ((A0.c) this.f15315a).g();
        return G.a;
    }
}
