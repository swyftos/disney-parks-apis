package com.google.android.gms.cloudmessaging;

import X4.AbstractC0766j;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C {
    private static C e;
    private final Context a;
    private final ScheduledExecutorService b;
    private x c = new x(this, null);
    private int d = 1;

    C(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized C b(Context context) {
        try {
            if (e == null) {
                I4.e.a();
                e = new C(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new C4.b("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    private final synchronized int f() {
        int i;
        i = this.d;
        this.d = i + 1;
        return i;
    }

    private final synchronized AbstractC0766j g(A a) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(a.toString()));
            }
            if (!this.c.g(a)) {
                x xVar = new x(this, null);
                this.c = xVar;
                xVar.g(a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a.b.a();
    }

    public final AbstractC0766j c(int i, Bundle bundle) {
        return g(new z(f(), i, bundle));
    }

    public final AbstractC0766j d(int i, Bundle bundle) {
        return g(new B(f(), i, bundle));
    }
}
