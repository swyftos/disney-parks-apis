package com.google.ar.core;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class f implements Runnable {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ g b;

    f(g gVar, AtomicBoolean atomicBoolean) {
        this.a = atomicBoolean;
        this.b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getAndSet(true)) {
            return;
        }
        LogInstrumentation.w("ARCore-InstallService", "requestInstall timed out, launching fullscreen.");
        g gVar = this.b;
        gVar.c.i(gVar.a, gVar.b);
    }
}
