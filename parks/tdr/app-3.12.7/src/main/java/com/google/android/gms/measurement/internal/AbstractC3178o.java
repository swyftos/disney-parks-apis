package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC3178o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Handler f30188d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3191q2 f30189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f30190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f30191c;

    AbstractC3178o(InterfaceC3191q2 interfaceC3191q2) {
        C2608m.l(interfaceC3191q2);
        this.f30189a = interfaceC3191q2;
        this.f30190b = new RunnableC3173n(this, interfaceC3191q2);
    }

    private final Handler f() {
        Handler handler;
        if (f30188d != null) {
            return f30188d;
        }
        synchronized (AbstractC3178o.class) {
            try {
                if (f30188d == null) {
                    f30188d = new com.google.android.gms.internal.measurement.W(this.f30189a.f().getMainLooper());
                }
                handler = f30188d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    final void b() {
        this.f30191c = 0L;
        f().removeCallbacks(this.f30190b);
    }

    public abstract void c();

    public final void d(long j10) {
        b();
        if (j10 >= 0) {
            this.f30191c = this.f30189a.c().a();
            if (f().postDelayed(this.f30190b, j10)) {
                return;
            }
            this.f30189a.b().r().b("Failed to schedule delayed post. time", Long.valueOf(j10));
        }
    }

    public final boolean e() {
        return this.f30191c != 0;
    }
}
