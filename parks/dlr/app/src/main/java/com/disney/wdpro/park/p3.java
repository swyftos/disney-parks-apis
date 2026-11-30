package com.disney.wdpro.park;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class p3 implements tk0.e<ExecutorService> {
    private final n1 module;

    private p3(n1 n1Var) {
        this.module = n1Var;
    }

    public static p3 a(n1 n1Var) {
        return new p3(n1Var);
    }

    public static ExecutorService c(n1 n1Var) {
        return (ExecutorService) tk0.i.e(n1Var.A0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExecutorService get() {
        return c(this.module);
    }
}
