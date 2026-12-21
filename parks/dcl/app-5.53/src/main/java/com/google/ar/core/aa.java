package com.google.ar.core;

import android.content.Context;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: InstallServiceImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
final class aa implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ h b;
    final /* synthetic */ x c;

    aa(x xVar, Context context, h hVar) {
        this.a = context;
        this.b = hVar;
        this.c = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.f().e(this.a.getApplicationInfo().packageName, x.k(), new z(this));
        } catch (RemoteException e) {
            LogInstrumentation.e("ARCore-InstallService", "requestInfo threw", e);
            this.b.a(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }
}
