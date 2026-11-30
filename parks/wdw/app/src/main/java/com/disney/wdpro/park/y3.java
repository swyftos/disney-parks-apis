package com.disney.wdpro.park;

import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public final class y3 implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.support.bottombar.x> configSourceProvider;
    private final jm0.j<List<com.disney.wdpro.support.bottombar.k>> itemsProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.support.bottombar.i0> strategyProvider;

    private y3(n1 n1Var, jm0.j<List<com.disney.wdpro.support.bottombar.k>> jVar, jm0.j<com.disney.wdpro.support.bottombar.i0> jVar2, jm0.j<com.disney.wdpro.support.bottombar.x> jVar3) {
        this.module = n1Var;
        this.itemsProvider = jVar;
        this.strategyProvider = jVar2;
        this.configSourceProvider = jVar3;
    }

    public static y3 a(n1 n1Var, jm0.j<List<com.disney.wdpro.support.bottombar.k>> jVar, jm0.j<com.disney.wdpro.support.bottombar.i0> jVar2, jm0.j<com.disney.wdpro.support.bottombar.x> jVar3) {
        return new y3(n1Var, jVar, jVar2, jVar3);
    }

    public static androidx.lifecycle.r1 c(n1 n1Var, List<com.disney.wdpro.support.bottombar.k> list, com.disney.wdpro.support.bottombar.i0 i0Var, com.disney.wdpro.support.bottombar.x xVar) {
        return (androidx.lifecycle.r1) jm0.i.e(n1Var.J0(list, i0Var, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (List) this.itemsProvider.get(), (com.disney.wdpro.support.bottombar.i0) this.strategyProvider.get(), (com.disney.wdpro.support.bottombar.x) this.configSourceProvider.get());
    }
}
