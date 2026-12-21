package com.google.android.gms.common.api.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class L implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.b f26410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ M f26411b;

    L(M m10, com.google.android.gms.common.b bVar) {
        this.f26411b = m10;
        this.f26410a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M m10 = this.f26411b;
        I i10 = (I) m10.f26418f.f26467j.get(m10.f26414b);
        if (i10 == null) {
            return;
        }
        if (!this.f26410a.a0()) {
            i10.F(this.f26410a, null);
            return;
        }
        this.f26411b.f26417e = true;
        if (this.f26411b.f26413a.h()) {
            this.f26411b.i();
            return;
        }
        try {
            M m11 = this.f26411b;
            m11.f26413a.k(null, m11.f26413a.j());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            this.f26411b.f26413a.c("Failed to get service from broker.");
            i10.F(new com.google.android.gms.common.b(10), null);
        }
    }
}
