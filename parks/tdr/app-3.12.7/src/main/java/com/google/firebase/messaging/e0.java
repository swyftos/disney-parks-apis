package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TopicsStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<e0> f32043d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f32044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a0 f32045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f32046c;

    private e0(SharedPreferences sharedPreferences, Executor executor) {
        this.f32046c = executor;
        this.f32044a = sharedPreferences;
    }

    public static synchronized e0 b(Context context, Executor executor) {
        e0 e0Var;
        try {
            WeakReference<e0> weakReference = f32043d;
            e0Var = weakReference != null ? weakReference.get() : null;
            if (e0Var == null) {
                e0Var = new e0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                e0Var.d();
                f32043d = new WeakReference<>(e0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return e0Var;
    }

    private synchronized void d() {
        this.f32045b = a0.d(this.f32044a, "topic_operation_queue", ",", this.f32046c);
    }

    synchronized boolean a(d0 d0Var) {
        return this.f32045b.b(d0Var.e());
    }

    synchronized d0 c() {
        return d0.a(this.f32045b.f());
    }

    synchronized boolean e(d0 d0Var) {
        return this.f32045b.g(d0Var.e());
    }
}
