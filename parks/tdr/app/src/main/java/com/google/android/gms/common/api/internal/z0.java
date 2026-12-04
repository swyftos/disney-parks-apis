package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class z0 implements Runnable {
    final /* synthetic */ LifecycleCallback a;
    final /* synthetic */ String b;
    final /* synthetic */ A0 c;

    z0(A0 a0, LifecycleCallback lifecycleCallback, String str) {
        this.c = a0;
        this.a = lifecycleCallback;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        A0 a0 = this.c;
        if (a0.b > 0) {
            LifecycleCallback lifecycleCallback = this.a;
            if (a0.c != null) {
                bundle = a0.c.getBundle(this.b);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (this.c.b >= 2) {
            this.a.j();
        }
        if (this.c.b >= 3) {
            this.a.h();
        }
        if (this.c.b >= 4) {
            this.a.k();
        }
        if (this.c.b >= 5) {
            this.a.g();
        }
    }
}
