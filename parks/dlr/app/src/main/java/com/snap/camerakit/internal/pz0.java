package com.snap.camerakit.internal;

import android.os.Process;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class pz0 extends Thread {
    public final /* synthetic */ n91 a;
    public final /* synthetic */ Runnable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz0(n91 n91Var, Runnable runnable, String str) {
        super(null, null, str);
        this.a = n91Var;
        this.b = runnable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.a.b);
        Runnable runnable = this.b;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // java.lang.Thread
    public final synchronized void start() {
        try {
            new pp0(this).a();
        } catch (InternalError e) {
            if (!"Thread starting during runtime shutdown".equals(e.getMessage())) {
                throw e;
            }
            LogInstrumentation.d("ThreadFactory", "Thread start encountered an exception during JVM shutdown", e);
        }
    }
}
