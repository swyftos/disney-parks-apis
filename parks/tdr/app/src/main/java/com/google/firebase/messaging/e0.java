package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TopicsStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class e0 {
    private static WeakReference<e0> d;
    private final SharedPreferences a;
    private a0 b;
    private final Executor c;

    private e0(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }

    public static synchronized e0 b(Context context, Executor executor) {
        e0 e0Var;
        try {
            WeakReference<e0> weakReference = d;
            e0Var = weakReference != null ? weakReference.get() : null;
            if (e0Var == null) {
                e0Var = new e0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                e0Var.d();
                d = new WeakReference<>(e0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return e0Var;
    }

    private synchronized void d() {
        this.b = a0.d(this.a, "topic_operation_queue", ",", this.c);
    }

    synchronized boolean a(d0 d0Var) {
        return this.b.b(d0Var.e());
    }

    synchronized d0 c() {
        return d0.a(this.b.f());
    }

    synchronized boolean e(d0 d0Var) {
        return this.b.g(d0Var.e());
    }
}
