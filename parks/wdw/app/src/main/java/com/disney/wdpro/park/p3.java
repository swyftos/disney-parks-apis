package com.disney.wdpro.park;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes22.dex */
public final class p3 implements jm0.e<ScheduledExecutorService> {
    private final n1 module;

    private p3(n1 n1Var) {
        this.module = n1Var;
    }

    public static p3 a(n1 n1Var) {
        return new p3(n1Var);
    }

    public static ScheduledExecutorService c(n1 n1Var) {
        return (ScheduledExecutorService) jm0.i.e(n1Var.A0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScheduledExecutorService get() {
        return c(this.module);
    }
}
