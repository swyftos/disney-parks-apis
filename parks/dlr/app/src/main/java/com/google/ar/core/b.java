package com.google.ar.core;

import android.content.Context;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Instrumented
final class b implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ y b;
    final /* synthetic */ o0 c;

    b(o0 o0Var, Context context, y yVar) {
        this.a = context;
        this.b = yVar;
        this.c = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.f().e(this.a.getApplicationInfo().packageName, o0.k(), new q0(this.b));
        } catch (RemoteException e) {
            LogInstrumentation.e("ARCore-InstallService", "requestInfo threw", e);
            this.b.a(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }
}
