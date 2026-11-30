package com.disney.wdpro.park;

import java.util.Set;

/* JADX INFO: loaded from: classes22.dex */
public final class k2 implements jm0.e<q0> {
    private final n1 module;
    private final jm0.j<Set<androidx.work.w0>> workFactorySetProvider;

    private k2(n1 n1Var, jm0.j<Set<androidx.work.w0>> jVar) {
        this.module = n1Var;
        this.workFactorySetProvider = jVar;
    }

    public static k2 a(n1 n1Var, jm0.j<Set<androidx.work.w0>> jVar) {
        return new k2(n1Var, jVar);
    }

    public static q0 c(n1 n1Var, Set<androidx.work.w0> set) {
        return (q0) jm0.i.e(n1Var.V(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q0 get() {
        return c(this.module, (Set) this.workFactorySetProvider.get());
    }
}
