package com.google.ar.core;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.ar.core.exceptions.FatalException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: InstallServiceImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
final class ad extends com.google.ar.core.dependencies.i {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ af b;

    ad(af afVar, AtomicBoolean atomicBoolean) {
        this.a = atomicBoolean;
        this.b = afVar;
    }

    @Override // com.google.ar.core.dependencies.j
    public final void b(Bundle bundle) throws RemoteException {
        if (this.a.getAndSet(true)) {
        }
        int i = bundle.getInt("error.code", -100);
        int i2 = bundle.getInt("install.status", 0);
        if (i2 == 4) {
            this.b.b.a(w.COMPLETED);
            return;
        }
        if (i != 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 40);
            sb.append("requestInstall = ");
            sb.append(i);
            sb.append(", launching fullscreen.");
            LogInstrumentation.w("ARCore-InstallService", sb.toString());
            af afVar = this.b;
            afVar.c.i(afVar.a, afVar.b);
            return;
        }
        if (bundle.containsKey("resolution.intent")) {
            af afVar2 = this.b;
            afVar2.c.j(afVar2.a, bundle, afVar2.b);
            return;
        }
        if (i2 == 10) {
            af afVar3 = this.b;
            afVar3.b.b(new FatalException("Unexpected REQUIRES_UI_INTENT install status without an intent."));
            return;
        }
        switch (i2) {
            case 1:
            case 2:
            case 3:
                this.b.b.a(w.ACCEPTED);
                break;
            case 4:
                this.b.b.a(w.COMPLETED);
                break;
            case 5:
                af afVar4 = this.b;
                afVar4.b.b(new FatalException("Unexpected FAILED install status without error."));
                break;
            case 6:
                this.b.b.a(w.CANCELLED);
                break;
            default:
                af afVar5 = this.b;
                afVar5.b.b(new FatalException(p.b((byte) 27, i2, "Unexpected install status: ")));
                break;
        }
    }

    @Override // com.google.ar.core.dependencies.j
    public final void c(Bundle bundle) throws RemoteException {
    }
}
