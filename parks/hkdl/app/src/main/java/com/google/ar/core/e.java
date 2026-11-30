package com.google.ar.core;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.ar.core.exceptions.FatalException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class e extends com.google.ar.core.dependencies.i {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ g b;

    e(g gVar, AtomicBoolean atomicBoolean) {
        this.a = atomicBoolean;
        this.b = gVar;
    }

    @Override // com.google.ar.core.dependencies.j
    public final void b(Bundle bundle) throws RemoteException {
        if (this.a.getAndSet(true)) {
        }
        int i = bundle.getInt("error.code", -100);
        int i2 = bundle.getInt("install.status", 0);
        if (i2 == 4) {
            this.b.b.a(m0.COMPLETED);
            return;
        }
        if (i != 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 40);
            sb.append("requestInstall = ");
            sb.append(i);
            sb.append(", launching fullscreen.");
            LogInstrumentation.w("ARCore-InstallService", sb.toString());
            g gVar = this.b;
            gVar.c.i(gVar.a, gVar.b);
            return;
        }
        if (bundle.containsKey("resolution.intent")) {
            g gVar2 = this.b;
            gVar2.c.j(gVar2.a, bundle, gVar2.b);
            return;
        }
        if (i2 == 10) {
            g gVar3 = this.b;
            gVar3.b.b(new FatalException("Unexpected REQUIRES_UI_INTENT install status without an intent."));
            return;
        }
        switch (i2) {
            case 1:
            case ImageMetadata.COLOR_CORRECTION_GAINS /* 2 */:
            case ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE /* 3 */:
                this.b.b.a(m0.ACCEPTED);
                break;
            case 4:
                this.b.b.a(m0.COMPLETED);
                break;
            case 5:
                g gVar4 = this.b;
                gVar4.b.b(new FatalException("Unexpected FAILED install status without error."));
                break;
            case 6:
                this.b.b.a(m0.CANCELLED);
                break;
            default:
                g gVar5 = this.b;
                gVar5.b.b(new FatalException(f0.b((byte) 27, i2, "Unexpected install status: ")));
                break;
        }
    }

    @Override // com.google.ar.core.dependencies.j
    public final void c(Bundle bundle) throws RemoteException {
    }
}
