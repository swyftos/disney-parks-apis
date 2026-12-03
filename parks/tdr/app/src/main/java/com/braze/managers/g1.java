package com.braze.managers;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g1 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f14603b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var, Ca.e eVar) {
        super(2, eVar);
        this.f14603b = h1Var;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new g1(this.f14603b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new g1(this.f14603b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i5 = this.f14602a;
        if (i5 == 0) {
            za.s.b(obj);
            h1 h1Var = this.f14603b;
            this.f14602a = 1;
            if (h1Var.a() == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za.s.b(obj);
        }
        return G.a;
    }
}
