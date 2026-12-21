package com.google.androidgamesdk;

import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
final class d extends Thread {
    public Handler a;
    private ReentrantLock b;
    private Condition c;

    private d() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.b = reentrantLock;
        this.c = reentrantLock.newCondition();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        LogInstrumentation.i("SwappyDisplayManager", "Starting looper thread");
        this.b.lock();
        Looper.prepare();
        this.a = new Handler();
        this.c.signal();
        this.b.unlock();
        Looper.loop();
        LogInstrumentation.i("SwappyDisplayManager", "Terminating looper thread");
    }

    @Override // java.lang.Thread
    public final void start() {
        this.b.lock();
        super.start();
        try {
            this.c.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.b.unlock();
    }
}
