package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzdv extends zzch {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final S4.s f27731f;

    zzdv(S4.s sVar) {
        this.f27731f = sVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final int d() {
        return System.identityHashCode(this.f27731f);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final void d0(String str, String str2, Bundle bundle, long j10) {
        this.f27731f.a(str, str2, bundle, j10);
    }
}
