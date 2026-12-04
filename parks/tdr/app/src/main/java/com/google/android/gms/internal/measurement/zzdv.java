package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzdv extends zzch {
    private final T4.s f;

    zzdv(T4.s sVar) {
        this.f = sVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final int d() {
        return System.identityHashCode(this.f);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final void d0(String str, String str2, Bundle bundle, long j) {
        this.f.a(str, str2, bundle, j);
    }
}
