package com.google.androidgamesdk;

import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class b extends Thread {
    public Handler a;

    private b() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        LogInstrumentation.i("ChoreographerCallback", "Starting looper thread");
        Looper.prepare();
        this.a = new Handler();
        Looper.loop();
        LogInstrumentation.i("ChoreographerCallback", "Terminating looper thread");
    }
}
