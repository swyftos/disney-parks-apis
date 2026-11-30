package com.google.ar.core;

import android.content.pm.PackageInstaller;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class c extends PackageInstaller.SessionCallback {
    final Map a = new HashMap();
    final /* synthetic */ l0 b;
    final /* synthetic */ n0 c;

    c(n0 n0Var, l0 l0Var) {
        this.b = l0Var;
        this.c = n0Var;
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onActiveChanged(int i, boolean z) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onBadgingChanged(int i) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onCreated(int i) {
        this.a.put(Integer.valueOf(i), this.c.g().getSessionInfo(i));
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onFinished(int i, boolean z) {
        PackageInstaller.SessionInfo sessionInfo = (PackageInstaller.SessionInfo) this.a.remove(Integer.valueOf(i));
        if (sessionInfo == null || !"com.google.ar.core".equals(sessionInfo.getAppPackageName())) {
            return;
        }
        LogInstrumentation.i("ARCore-InstallService", "Detected ARCore install completion");
        this.b.a(m0.COMPLETED);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onProgressChanged(int i, float f) {
    }
}
