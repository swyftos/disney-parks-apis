package com.google.android.gms.common.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f26621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26622b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC2597b f26623c;

    public T(AbstractC2597b abstractC2597b, Object obj) {
        this.f26623c = abstractC2597b;
        this.f26621a = obj;
    }

    protected abstract void a(Object obj);

    protected abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f26621a;
                if (this.f26622b) {
                    Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f26622b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f26621a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f26623c.f26655r) {
            this.f26623c.f26655r.remove(this);
        }
    }
}
