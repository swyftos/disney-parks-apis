package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class g0 extends AbstractC2603h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f26721f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f26722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Handler f26723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f0 f26724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p331z4.a f26725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f26726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f26727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile Executor f26728m;

    g0(Context context, Looper looper, Executor executor) {
        f0 f0Var = new f0(this, null);
        this.f26724i = f0Var;
        this.f26722g = context.getApplicationContext();
        this.f26723h = new I4.c(looper, f0Var);
        this.f26725j = p331z4.a.b();
        this.f26726k = 5000L;
        this.f26727l = 300000L;
        this.f26728m = executor;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2603h
    protected final void d(b0 b0Var, ServiceConnection serviceConnection, String str) {
        C2608m.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f26721f) {
            try {
                d0 d0Var = (d0) this.f26721f.get(b0Var);
                if (d0Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + b0Var.toString());
                }
                if (!d0Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + b0Var.toString());
                }
                d0Var.f(serviceConnection, str);
                if (d0Var.i()) {
                    this.f26723h.sendMessageDelayed(this.f26723h.obtainMessage(0, b0Var), this.f26726k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2603h
    protected final boolean f(b0 b0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        C2608m.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f26721f) {
            try {
                d0 d0Var = (d0) this.f26721f.get(b0Var);
                if (executor == null) {
                    executor = this.f26728m;
                }
                if (d0Var == null) {
                    d0Var = new d0(this, b0Var);
                    d0Var.d(serviceConnection, serviceConnection, str);
                    d0Var.e(str, executor);
                    this.f26721f.put(b0Var, d0Var);
                } else {
                    this.f26723h.removeMessages(0, b0Var);
                    if (d0Var.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + b0Var.toString());
                    }
                    d0Var.d(serviceConnection, serviceConnection, str);
                    int iA = d0Var.a();
                    if (iA == 1) {
                        serviceConnection.onServiceConnected(d0Var.b(), d0Var.c());
                    } else if (iA == 2) {
                        d0Var.e(str, executor);
                    }
                }
                zJ = d0Var.j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zJ;
    }
}
