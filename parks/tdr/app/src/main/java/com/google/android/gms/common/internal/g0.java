package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class g0 extends AbstractC0814h {
    private final HashMap f = new HashMap();
    private final Context g;
    private volatile Handler h;
    private final f0 i;
    private final A4.a j;
    private final long k;
    private final long l;
    private volatile Executor m;

    g0(Context context, Looper looper, Executor executor) {
        f0 f0Var = new f0(this, null);
        this.i = f0Var;
        this.g = context.getApplicationContext();
        this.h = new J4.c(looper, f0Var);
        this.j = A4.a.b();
        this.k = 5000L;
        this.l = 300000L;
        this.m = executor;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0814h
    protected final void d(b0 b0Var, ServiceConnection serviceConnection, String str) {
        C0819m.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            try {
                d0 d0Var = (d0) this.f.get(b0Var);
                if (d0Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + b0Var.toString());
                }
                if (!d0Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + b0Var.toString());
                }
                d0Var.f(serviceConnection, str);
                if (d0Var.i()) {
                    this.h.sendMessageDelayed(this.h.obtainMessage(0, b0Var), this.k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0814h
    protected final boolean f(b0 b0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        C0819m.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            try {
                d0 d0Var = (d0) this.f.get(b0Var);
                if (executor == null) {
                    executor = this.m;
                }
                if (d0Var == null) {
                    d0Var = new d0(this, b0Var);
                    d0Var.d(serviceConnection, serviceConnection, str);
                    d0Var.e(str, executor);
                    this.f.put(b0Var, d0Var);
                } else {
                    this.h.removeMessages(0, b0Var);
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
