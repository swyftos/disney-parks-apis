package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
final class d1 {
    private static WeakReference<d1> d;
    private final SharedPreferences a;
    private z0 b;
    private final Executor c;

    private d1(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }

    public static synchronized d1 b(Context context, Executor executor) {
        d1 d1Var;
        try {
            WeakReference<d1> weakReference = d;
            d1Var = weakReference != null ? weakReference.get() : null;
            if (d1Var == null) {
                d1Var = new d1(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                d1Var.d();
                d = new WeakReference<>(d1Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return d1Var;
    }

    private synchronized void d() {
        this.b = z0.d(this.a, "topic_operation_queue", ",", this.c);
    }

    synchronized boolean a(c1 c1Var) {
        return this.b.b(c1Var.e());
    }

    synchronized c1 c() {
        return c1.a(this.b.f());
    }

    synchronized boolean e(c1 c1Var) {
        return this.b.g(c1Var.e());
    }
}
