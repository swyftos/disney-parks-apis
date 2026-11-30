package com.disney.wdpro.park;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class l2 implements tk0.e<q0> {
    private final n1 module;
    private final tk0.j<Set<androidx.work.w0>> workFactorySetProvider;

    private l2(n1 n1Var, tk0.j<Set<androidx.work.w0>> jVar) {
        this.module = n1Var;
        this.workFactorySetProvider = jVar;
    }

    public static l2 a(n1 n1Var, tk0.j<Set<androidx.work.w0>> jVar) {
        return new l2(n1Var, jVar);
    }

    public static q0 c(n1 n1Var, Set<androidx.work.w0> set) {
        return (q0) tk0.i.e(n1Var.W(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q0 get() {
        return c(this.module, (Set) this.workFactorySetProvider.get());
    }
}
