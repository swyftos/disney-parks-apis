package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class a4 implements jm0.e<androidx.work.c> {
    private final n1 module;
    private final jm0.j<q0> parkDelegatingWorkerFactoryProvider;

    private a4(n1 n1Var, jm0.j<q0> jVar) {
        this.module = n1Var;
        this.parkDelegatingWorkerFactoryProvider = jVar;
    }

    public static a4 a(n1 n1Var, jm0.j<q0> jVar) {
        return new a4(n1Var, jVar);
    }

    public static androidx.work.c c(n1 n1Var, q0 q0Var) {
        return (androidx.work.c) jm0.i.e(n1Var.L0(q0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.work.c get() {
        return c(this.module, (q0) this.parkDelegatingWorkerFactoryProvider.get());
    }
}
