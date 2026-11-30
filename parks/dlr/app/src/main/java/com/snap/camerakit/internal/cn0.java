package com.snap.camerakit.internal;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class cn0 extends HandlerThread implements Handler.Callback {
    public jl2 a;
    public Handler b;
    public Error c;
    public RuntimeException d;
    public gw1 e;

    public cn0() {
        super("ExoPlayer:DummySurface");
    }

    public final gw1 a(int i) {
        boolean z;
        start();
        Handler handler = new Handler(getLooper(), this);
        this.b = handler;
        this.a = new jl2(handler);
        synchronized (this) {
            z = false;
            this.b.obtainMessage(1, i, 0).sendToTarget();
            while (this.e == null && this.d == null && this.c == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = this.c;
        if (error != null) {
            throw error;
        }
        gw1 gw1Var = this.e;
        gw1Var.getClass();
        return gw1Var;
    }

    public final void b(int i) {
        this.a.getClass();
        this.a.b(i);
        SurfaceTexture surfaceTexture = this.a.f;
        surfaceTexture.getClass();
        this.e = new gw1(this, surfaceTexture, i != 0);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i != 1) {
                if (i != 2) {
                    return true;
                }
                try {
                    this.a.getClass();
                    this.a.a();
                } catch (Throwable th) {
                    try {
                        LogInstrumentation.e("DummySurface", bn5.a("Failed to release dummy surface", th));
                    } finally {
                        quit();
                    }
                }
                return true;
            }
            try {
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    LogInstrumentation.e("DummySurface", bn5.a("Failed to initialize dummy surface", e));
                    this.c = e;
                    synchronized (this) {
                        notify();
                    }
                }
            } catch (RuntimeException e2) {
                LogInstrumentation.e("DummySurface", bn5.a("Failed to initialize dummy surface", e2));
                this.d = e2;
                synchronized (this) {
                    notify();
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
