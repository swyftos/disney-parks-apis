package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r53 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        lg2 lg2VarB;
        List list = lg2.d;
        for (Throwable cause = (Throwable) gt0.a(th, "t"); cause != null; cause = cause.getCause()) {
            if (cause instanceof yq2) {
                lg2VarB = ((yq2) cause).a;
            } else if (cause instanceof rv3) {
                lg2VarB = ((rv3) cause).a;
            }
            throw lg2VarB.e("Uncaught exception in the SynchronizationContext. Re-thrown.").d();
        }
        lg2VarB = lg2.g.b(th);
        throw lg2VarB.e("Uncaught exception in the SynchronizationContext. Re-thrown.").d();
    }
}
