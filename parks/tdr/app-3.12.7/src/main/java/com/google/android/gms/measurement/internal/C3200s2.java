package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3200s2 implements S4.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ W1 f30299a;

    C3200s2(C3205t2 c3205t2, W1 w10) {
        this.f30299a = w10;
    }

    @Override // S4.e
    public final boolean zza() {
        return this.f30299a.q() && Log.isLoggable(this.f30299a.b().C(), 3);
    }
}
