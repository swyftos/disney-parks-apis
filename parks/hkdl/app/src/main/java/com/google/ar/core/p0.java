package com.google.ar.core;

import android.os.Bundle;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class p0 extends com.google.ar.core.dependencies.i {
    final /* synthetic */ b a;

    p0(b bVar) {
        this.a = bVar;
    }

    @Override // com.google.ar.core.dependencies.j
    public final void b(Bundle bundle) throws RemoteException {
    }

    @Override // com.google.ar.core.dependencies.j
    public final void c(Bundle bundle) throws RemoteException {
        int i = bundle.getInt("error.code", -100);
        if (i == -5) {
            LogInstrumentation.e("ARCore-InstallService", "The device is not supported.");
            this.a.b.a(ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE);
        } else if (i == -3) {
            LogInstrumentation.e("ARCore-InstallService", "The Google Play application must be updated.");
            this.a.b.a(ArCoreApk.Availability.UNKNOWN_ERROR);
        } else if (i == 0) {
            this.a.b.a(ArCoreApk.Availability.SUPPORTED_NOT_INSTALLED);
        } else {
            LogInstrumentation.e("ARCore-InstallService", f0.b((byte) 22, i, "requestInfo returned: "));
            this.a.b.a(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }
}
