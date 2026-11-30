package com.disney.wdpro.park;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class z3 implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.support.bottombar.x> configSourceProvider;
    private final tk0.j<List<com.disney.wdpro.support.bottombar.k>> itemsProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.support.bottombar.i0> strategyProvider;

    private z3(n1 n1Var, tk0.j<List<com.disney.wdpro.support.bottombar.k>> jVar, tk0.j<com.disney.wdpro.support.bottombar.i0> jVar2, tk0.j<com.disney.wdpro.support.bottombar.x> jVar3) {
        this.module = n1Var;
        this.itemsProvider = jVar;
        this.strategyProvider = jVar2;
        this.configSourceProvider = jVar3;
    }

    public static z3 a(n1 n1Var, tk0.j<List<com.disney.wdpro.support.bottombar.k>> jVar, tk0.j<com.disney.wdpro.support.bottombar.i0> jVar2, tk0.j<com.disney.wdpro.support.bottombar.x> jVar3) {
        return new z3(n1Var, jVar, jVar2, jVar3);
    }

    public static androidx.lifecycle.r1 c(n1 n1Var, List<com.disney.wdpro.support.bottombar.k> list, com.disney.wdpro.support.bottombar.i0 i0Var, com.disney.wdpro.support.bottombar.x xVar) {
        return (androidx.lifecycle.r1) tk0.i.e(n1Var.K0(list, i0Var, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (List) this.itemsProvider.get(), (com.disney.wdpro.support.bottombar.i0) this.strategyProvider.get(), (com.disney.wdpro.support.bottombar.x) this.configSourceProvider.get());
    }
}
