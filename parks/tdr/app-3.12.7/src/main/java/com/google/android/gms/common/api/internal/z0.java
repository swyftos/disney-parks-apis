package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f26557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f26558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ A0 f26559c;

    z0(A0 a10, LifecycleCallback lifecycleCallback, String str) {
        this.f26559c = a10;
        this.f26557a = lifecycleCallback;
        this.f26558b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        A0 a10 = this.f26559c;
        if (a10.f26386b > 0) {
            LifecycleCallback lifecycleCallback = this.f26557a;
            if (a10.f26387c != null) {
                bundle = a10.f26387c.getBundle(this.f26558b);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (this.f26559c.f26386b >= 2) {
            this.f26557a.j();
        }
        if (this.f26559c.f26386b >= 3) {
            this.f26557a.h();
        }
        if (this.f26559c.f26386b >= 4) {
            this.f26557a.k();
        }
        if (this.f26559c.f26386b >= 5) {
            this.f26557a.g();
        }
    }
}
