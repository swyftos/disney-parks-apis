package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzkm implements zzfe {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzkk zzb;

    zzkm(zzkk zzkkVar, String str) {
        this.zzb = zzkkVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.measurement.internal.zzfe
    public final void zza(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.zzb.zza(i, th, bArr, this.zza);
    }
}
