package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u1 implements tk0.e<vo.a> {
    private final tk0.j<DasApi> dasApiProvider;
    private final tk0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final a1 module;

    private u1(a1 a1Var, tk0.j<DasApi> jVar, tk0.j<kotlinx.coroutines.l0> jVar2) {
        this.module = a1Var;
        this.dasApiProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static u1 a(a1 a1Var, tk0.j<DasApi> jVar, tk0.j<kotlinx.coroutines.l0> jVar2) {
        return new u1(a1Var, jVar, jVar2);
    }

    public static vo.a c(a1 a1Var, DasApi dasApi, kotlinx.coroutines.l0 l0Var) {
        return (vo.a) tk0.i.e(a1Var.v(dasApi, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public vo.a get() {
        return c(this.module, (DasApi) this.dasApiProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get());
    }
}
