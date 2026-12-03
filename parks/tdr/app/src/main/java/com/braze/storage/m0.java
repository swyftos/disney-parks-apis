package com.braze.storage;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m0 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15219c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(A0.f.a aVar, Object obj, Ca.e eVar) {
        super(2, eVar);
        this.f15218b = aVar;
        this.f15219c = obj;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        m0 m0Var = new m0(this.f15218b, this.f15219c, eVar);
        m0Var.f15217a = obj;
        return m0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((A0.c) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        ((A0.c) this.f15217a).k(this.f15218b, this.f15219c);
        return G.a;
    }
}
