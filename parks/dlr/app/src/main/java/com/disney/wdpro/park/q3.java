package com.disney.wdpro.park;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class q3 implements tk0.e<ScheduledExecutorService> {
    private final n1 module;

    private q3(n1 n1Var) {
        this.module = n1Var;
    }

    public static q3 a(n1 n1Var) {
        return new q3(n1Var);
    }

    public static ScheduledExecutorService c(n1 n1Var) {
        return (ScheduledExecutorService) tk0.i.e(n1Var.B0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScheduledExecutorService get() {
        return c(this.module);
    }
}
