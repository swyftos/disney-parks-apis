package com.google.androidgamesdk;

import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
