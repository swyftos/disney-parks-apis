package com.google.ar.core;

import android.app.Activity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Instrumented
final class f implements Runnable {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ Activity b;
    final /* synthetic */ g c;
    final /* synthetic */ m0 d;

    f(g gVar, AtomicBoolean atomicBoolean, Activity activity, m0 m0Var) {
        this.a = atomicBoolean;
        this.b = activity;
        this.d = m0Var;
        this.c = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getAndSet(true)) {
            return;
        }
        LogInstrumentation.w("ARCore-InstallService", "requestInstall timed out, launching fullscreen.");
        g gVar = this.c;
        gVar.c.i(this.b, this.d);
    }
}
