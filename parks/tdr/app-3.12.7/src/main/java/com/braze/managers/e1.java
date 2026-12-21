package com.braze.managers;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e1 extends p144kotlin.coroutines.jvm.internal.l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f24070b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var, Ca.e eVar) {
        super(1, eVar);
        this.f24070b = h1Var;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Ca.e eVar) {
        return new e1(this.f24070b, eVar);
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        return new e1(this.f24070b, (Ca.e) obj).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f24069a;
        if (i10 == 0) {
            p337za.s.b(obj);
            h1 h1Var = this.f24070b;
            this.f24069a = 1;
            if (h1Var.a() == objF) {
                return objF;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
        }
        return G.f62060a;
    }
}
