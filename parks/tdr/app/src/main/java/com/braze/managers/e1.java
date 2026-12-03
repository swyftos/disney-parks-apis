package com.braze.managers;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e1 extends kotlin.coroutines.jvm.internal.l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f14592b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var, Ca.e eVar) {
        super(1, eVar);
        this.f14592b = h1Var;
    }

    public final Ca.e create(Ca.e eVar) {
        return new e1(this.f14592b, eVar);
    }

    public final Object invoke(Object obj) {
        return new e1(this.f14592b, (Ca.e) obj).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i5 = this.f14591a;
        if (i5 == 0) {
            za.s.b(obj);
            h1 h1Var = this.f14592b;
            this.f14591a = 1;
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
