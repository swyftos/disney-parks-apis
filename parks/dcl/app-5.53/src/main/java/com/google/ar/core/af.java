package com.google.ar.core;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: InstallServiceImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
final class af implements Runnable {
    final /* synthetic */ Activity a;
    final /* synthetic */ v b;
    final /* synthetic */ x c;

    af(x xVar, Activity activity, v vVar) {
        this.a = activity;
        this.b = vVar;
        this.c = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            this.c.f().d(this.a.getApplicationInfo().packageName, Collections.singletonList(x.k()), new Bundle(), new ad(this, atomicBoolean));
            new Handler().postDelayed(new ae(this, atomicBoolean), 3000L);
        } catch (RemoteException e) {
            LogInstrumentation.w("ARCore-InstallService", "requestInstall threw, launching fullscreen.", e);
            this.c.i(this.a, this.b);
        }
    }
}
