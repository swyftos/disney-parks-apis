package com.google.ar.core;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class g implements Runnable {
    final /* synthetic */ Activity a;
    final /* synthetic */ l0 b;
    final /* synthetic */ n0 c;

    g(n0 n0Var, Activity activity, l0 l0Var) {
        this.a = activity;
        this.b = l0Var;
        this.c = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            this.c.f().d(this.a.getApplicationInfo().packageName, Collections.singletonList(n0.k()), new Bundle(), new e(this, atomicBoolean));
            new Handler().postDelayed(new f(this, atomicBoolean), 3000L);
        } catch (RemoteException e) {
            LogInstrumentation.w("ARCore-InstallService", "requestInstall threw, launching fullscreen.", e);
            this.c.i(this.a, this.b);
        }
    }
}
