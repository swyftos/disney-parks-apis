package com.google.android.datatransport.cct;

import com.google.android.datatransport.runtime.retries.RetryStrategy;

/* JADX INFO: compiled from: com.google.android.datatransport:transport-backend-cct@@2.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final /* synthetic */ class zzb implements RetryStrategy {
    private static final zzb zza = new zzb();

    private zzb() {
    }

    public static RetryStrategy zza() {
        return zza;
    }

    @Override // com.google.android.datatransport.runtime.retries.RetryStrategy
    public Object shouldRetry(Object obj, Object obj2) {
        return zzc.zza((zzc.zza) obj, (zzc.zzb) obj2);
    }
}
