package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w65 implements Runnable {
    public final /* synthetic */ uq5 a;

    public w65(uq5 uq5Var) {
        this.a = uq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uq5 uq5Var = this.a;
        if (!uq5Var.f) {
            uq5Var.g = null;
            return;
        }
        si4 si4Var = uq5Var.d;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(si4Var.a(), timeUnit);
        uq5 uq5Var2 = this.a;
        long j = uq5Var2.e - jConvert;
        if (j > 0) {
            uq5Var2.g = uq5Var2.a.schedule(new wg5(uq5Var2), j, timeUnit);
            return;
        }
        uq5Var2.f = false;
        uq5Var2.g = null;
        uq5Var2.c.run();
    }
}
