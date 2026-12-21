package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class x0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f26550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f26551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y0 f26552c;

    x0(y0 y0Var, LifecycleCallback lifecycleCallback, String str) {
        this.f26552c = y0Var;
        this.f26550a = lifecycleCallback;
        this.f26551b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        y0 y0Var = this.f26552c;
        if (y0Var.f26555b > 0) {
            LifecycleCallback lifecycleCallback = this.f26550a;
            if (y0Var.f26556c != null) {
                bundle = y0Var.f26556c.getBundle(this.f26551b);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (this.f26552c.f26555b >= 2) {
            this.f26550a.j();
        }
        if (this.f26552c.f26555b >= 3) {
            this.f26550a.h();
        }
        if (this.f26552c.f26555b >= 4) {
            this.f26550a.k();
        }
        if (this.f26552c.f26555b >= 5) {
            this.f26550a.g();
        }
    }
}
