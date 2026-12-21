package com.google.firebase.messaging;

import W4.AbstractC2002j;
import W4.InterfaceC1997e;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WakeLockHolder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f32083a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f32084b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static V4.a f32085c;

    private static void b(Context context) {
        if (f32085c == null) {
            V4.a aVar = new V4.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f32085c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Intent intent) {
        synchronized (f32084b) {
            try {
                if (f32085c != null && d(intent)) {
                    f(intent, false);
                    f32085c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    @SuppressLint({"TaskMainThread"})
    static void e(Context context, o0 o0Var, final Intent intent) {
        synchronized (f32084b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                if (!zD) {
                    f32085c.a(f32083a);
                }
                o0Var.d(intent).b(new InterfaceC1997e() { // from class: com.google.firebase.messaging.i0
                    @Override // W4.InterfaceC1997e
                    public final void a(AbstractC2002j abstractC2002j) {
                        j0.c(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void f(Intent intent, boolean z10) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z10);
    }

    static ComponentName g(Context context, Intent intent) {
        synchronized (f32084b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zD) {
                    f32085c.a(f32083a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
