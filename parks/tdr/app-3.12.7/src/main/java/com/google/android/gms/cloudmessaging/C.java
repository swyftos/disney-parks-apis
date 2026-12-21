package com.google.android.gms.cloudmessaging;

import W4.AbstractC2002j;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static C f26275e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f26277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x f26278c = new x(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26279d = 1;

    C(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f26277b = scheduledExecutorService;
        this.f26276a = context.getApplicationContext();
    }

    public static synchronized C b(Context context) {
        try {
            if (f26275e == null) {
                H4.e.a();
                f26275e = new C(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new B4.b("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26275e;
    }

    private final synchronized int f() {
        int i10;
        i10 = this.f26279d;
        this.f26279d = i10 + 1;
        return i10;
    }

    private final synchronized AbstractC2002j g(A a10) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(a10.toString()));
            }
            if (!this.f26278c.g(a10)) {
                x xVar = new x(this, null);
                this.f26278c = xVar;
                xVar.g(a10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a10.f26272b.a();
    }

    public final AbstractC2002j c(int i10, Bundle bundle) {
        return g(new z(f(), i10, bundle));
    }

    public final AbstractC2002j d(int i10, Bundle bundle) {
        return g(new B(f(), i10, bundle));
    }
}
