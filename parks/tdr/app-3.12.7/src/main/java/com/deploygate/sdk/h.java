package com.deploygate.sdk;

import android.util.Log;

/* JADX INFO: compiled from: DeployGateUncaughtExceptionHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class h implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f25588a;

    public h(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f25588a = uncaughtExceptionHandler;
    }

    private void a(Throwable th) {
        DeployGate deployGateF = DeployGate.F();
        if (deployGateF != null) {
            deployGateF.W(th);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Log.v("DGExceptionHandler", "DeployGate caught an exception, trying to send to the service");
        try {
            a(th);
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f25588a;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            try {
                Log.e("DGExceptionHandler", "failed to send exception:" + th2.getMessage(), th2);
                if (this.f25588a != null) {
                    uncaughtExceptionHandler = this.f25588a;
                }
            } finally {
                uncaughtExceptionHandler = this.f25588a;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            }
        }
    }
}
