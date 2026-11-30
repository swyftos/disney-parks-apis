package com.snap.camerakit.internal;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gx5 implements Runnable {
    public static final Logger b = Logger.getLogger(gx5.class.getName());
    public final Runnable a;

    public gx5(Runnable runnable) {
        this.a = (Runnable) gt0.a(runnable, "task");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.run();
        } catch (Throwable th) {
            b.log(Level.SEVERE, "Exception while executing runnable " + this.a, th);
            yo.b(th);
            throw new AssertionError(th);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.a + ")";
    }
}
