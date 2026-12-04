package com.google.android.gms.common.api.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class L implements Runnable {
    final /* synthetic */ com.google.android.gms.common.b a;
    final /* synthetic */ M b;

    L(M m, com.google.android.gms.common.b bVar) {
        this.b = m;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M m = this.b;
        I i = (I) m.f.j.get(m.b);
        if (i == null) {
            return;
        }
        if (!this.a.a0()) {
            i.F(this.a, null);
            return;
        }
        this.b.e = true;
        if (this.b.a.h()) {
            this.b.i();
            return;
        }
        try {
            M m2 = this.b;
            m2.a.k(null, m2.a.j());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            this.b.a.c("Failed to get service from broker.");
            i.F(new com.google.android.gms.common.b(10), null);
        }
    }
}
