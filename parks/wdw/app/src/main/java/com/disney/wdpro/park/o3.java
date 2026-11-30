package com.disney.wdpro.park;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes22.dex */
public final class o3 implements jm0.e<ExecutorService> {
    private final n1 module;

    private o3(n1 n1Var) {
        this.module = n1Var;
    }

    public static o3 a(n1 n1Var) {
        return new o3(n1Var);
    }

    public static ExecutorService c(n1 n1Var) {
        return (ExecutorService) jm0.i.e(n1Var.z0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExecutorService get() {
        return c(this.module);
    }
}
