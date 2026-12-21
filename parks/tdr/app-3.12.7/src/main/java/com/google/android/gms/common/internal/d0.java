package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class d0 implements ServiceConnection, h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f26688a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26689b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f26691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b0 f26692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ComponentName f26693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ g0 f26694g;

    public d0(g0 g0Var, b0 b0Var) {
        this.f26694g = g0Var;
        this.f26692e = b0Var;
    }

    public final int a() {
        return this.f26689b;
    }

    public final ComponentName b() {
        return this.f26693f;
    }

    public final IBinder c() {
        return this.f26691d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f26688a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        this.f26689b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (A4.l.l()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            g0 g0Var = this.f26694g;
            boolean zD = g0Var.f26725j.d(g0Var.f26722g, str, this.f26692e.b(g0Var.f26722g), this, 4225, executor);
            this.f26690c = zD;
            if (zD) {
                this.f26694g.f26723h.sendMessageDelayed(this.f26694g.f26723h.obtainMessage(1, this.f26692e), this.f26694g.f26727l);
            } else {
                this.f26689b = 2;
                try {
                    g0 g0Var2 = this.f26694g;
                    g0Var2.f26725j.c(g0Var2.f26722g, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f26688a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.f26694g.f26723h.removeMessages(1, this.f26692e);
        g0 g0Var = this.f26694g;
        g0Var.f26725j.c(g0Var.f26722g, this);
        this.f26690c = false;
        this.f26689b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f26688a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f26688a.isEmpty();
    }

    public final boolean j() {
        return this.f26690c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f26694g.f26721f) {
            try {
                this.f26694g.f26723h.removeMessages(1, this.f26692e);
                this.f26691d = iBinder;
                this.f26693f = componentName;
                Iterator it = this.f26688a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f26689b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f26694g.f26721f) {
            try {
                this.f26694g.f26723h.removeMessages(1, this.f26692e);
                this.f26691d = null;
                this.f26693f = componentName;
                Iterator it = this.f26688a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f26689b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
