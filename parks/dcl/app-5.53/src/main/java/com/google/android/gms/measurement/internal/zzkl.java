package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzkl implements zzfd {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzkj zzb;

    zzkl(zzkj zzkjVar, String str) {
        this.zzb = zzkjVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.measurement.internal.zzfd
    public final void zza(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.zzb.zza(i, th, bArr, this.zza);
    }
}
