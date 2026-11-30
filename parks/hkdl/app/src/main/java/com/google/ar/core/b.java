package com.google.ar.core;

import android.content.Context;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class b implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ x b;
    final /* synthetic */ n0 c;

    b(n0 n0Var, Context context, x xVar) {
        this.a = context;
        this.b = xVar;
        this.c = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.f().e(this.a.getApplicationInfo().packageName, n0.k(), new p0(this));
        } catch (RemoteException e) {
            LogInstrumentation.e("ARCore-InstallService", "requestInfo threw", e);
            this.b.a(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }
}
