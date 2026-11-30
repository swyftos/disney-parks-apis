package com.google.ar.core;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Instrumented
final class g implements Runnable {
    final /* synthetic */ Activity a;
    final /* synthetic */ m0 b;
    final /* synthetic */ o0 c;

    g(o0 o0Var, Activity activity, m0 m0Var) {
        this.a = activity;
        this.b = m0Var;
        this.c = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            com.google.ar.core.dependencies.h hVarF = this.c.f();
            Activity activity = this.a;
            String str = activity.getApplicationInfo().packageName;
            List listSingletonList = Collections.singletonList(o0.k());
            Bundle bundle = new Bundle();
            m0 m0Var = this.b;
            hVarF.d(str, listSingletonList, bundle, new e(this, atomicBoolean, m0Var, activity));
            new Handler().postDelayed(new f(this, atomicBoolean, activity, m0Var), 3000L);
        } catch (RemoteException e) {
            LogInstrumentation.w("ARCore-InstallService", "requestInstall threw, launching fullscreen.", e);
            this.c.i(this.a, this.b);
        }
    }
}
