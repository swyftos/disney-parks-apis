package com.google.ar.core;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ar.core.exceptions.FatalException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Instrumented
final class e extends com.google.ar.core.dependencies.i {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ Activity b;
    final /* synthetic */ g c;
    final /* synthetic */ m0 d;

    e(g gVar, AtomicBoolean atomicBoolean, m0 m0Var, Activity activity) {
        this.a = atomicBoolean;
        this.d = m0Var;
        this.b = activity;
        this.c = gVar;
    }

    @Override // com.google.ar.core.dependencies.j
    public final void b(Bundle bundle) throws RemoteException {
        if (this.a.getAndSet(true)) {
        }
        int i = bundle.getInt("error.code", -100);
        int i2 = bundle.getInt("install.status", 0);
        if (i2 == 4) {
            this.d.a(n0.COMPLETED);
            return;
        }
        if (i != 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 40);
            sb.append("requestInstall = ");
            sb.append(i);
            sb.append(", launching fullscreen.");
            LogInstrumentation.w("ARCore-InstallService", sb.toString());
            g gVar = this.c;
            gVar.c.i(this.b, this.d);
            return;
        }
        if (bundle.containsKey("resolution.intent")) {
            g gVar2 = this.c;
            gVar2.c.j(this.b, bundle, this.d);
            return;
        }
        if (i2 == 10) {
            this.d.b(new FatalException("Unexpected REQUIRES_UI_INTENT install status without an intent."));
            return;
        }
        switch (i2) {
            case ImageMetadata.COLOR_CORRECTION_TRANSFORM /* 1 */:
            case ImageMetadata.COLOR_CORRECTION_GAINS /* 2 */:
            case ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE /* 3 */:
                this.d.a(n0.ACCEPTED);
                break;
            case 4:
                this.d.a(n0.COMPLETED);
                break;
            case 5:
                this.d.b(new FatalException("Unexpected FAILED install status without error."));
                break;
            case 6:
                this.d.a(n0.CANCELLED);
                break;
            default:
                this.d.b(new FatalException(g0.b((byte) 27, i2, "Unexpected install status: ")));
                break;
        }
    }

    @Override // com.google.ar.core.dependencies.j
    public final void c(Bundle bundle) throws RemoteException {
    }
}
