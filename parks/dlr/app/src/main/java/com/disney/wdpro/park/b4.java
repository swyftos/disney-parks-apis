package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b4 implements tk0.e<androidx.work.c> {
    private final n1 module;
    private final tk0.j<q0> parkDelegatingWorkerFactoryProvider;

    private b4(n1 n1Var, tk0.j<q0> jVar) {
        this.module = n1Var;
        this.parkDelegatingWorkerFactoryProvider = jVar;
    }

    public static b4 a(n1 n1Var, tk0.j<q0> jVar) {
        return new b4(n1Var, jVar);
    }

    public static androidx.work.c c(n1 n1Var, q0 q0Var) {
        return (androidx.work.c) tk0.i.e(n1Var.M0(q0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.work.c get() {
        return c(this.module, (q0) this.parkDelegatingWorkerFactoryProvider.get());
    }
}
