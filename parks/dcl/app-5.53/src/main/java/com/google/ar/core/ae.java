package com.google.ar.core;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: InstallServiceImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
final class ae implements Runnable {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ af b;

    ae(af afVar, AtomicBoolean atomicBoolean) {
        this.a = atomicBoolean;
        this.b = afVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getAndSet(true)) {
            return;
        }
        LogInstrumentation.w("ARCore-InstallService", "requestInstall timed out, launching fullscreen.");
        af afVar = this.b;
        afVar.c.i(afVar.a, afVar.b);
    }
}
