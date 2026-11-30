package com.snap.camerakit.internal;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hy0 extends AtomicLong implements ThreadFactory {
    public final String a;
    public final int b;
    public final boolean c;

    public hy0(String str) {
        this.a = str;
        this.b = 5;
        this.c = false;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.a + '-' + incrementAndGet();
        Thread eo0Var = this.c ? new eo0(str, runnable) : new Thread(runnable, str);
        eo0Var.setPriority(this.b);
        eo0Var.setDaemon(true);
        return eo0Var;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return ej1.a(new StringBuilder("RxThreadFactory["), this.a, "]");
    }

    public hy0(String str, int i) {
        this.a = str;
        this.b = i;
        this.c = false;
    }

    public hy0(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = true;
    }
}
