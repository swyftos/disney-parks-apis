package com.google.android.gms.internal.maps;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final class zzbi extends zzbe {
    private final zzbk zza;

    zzbi(zzbk zzbkVar, int i) {
        super(zzbkVar.size(), i);
        this.zza = zzbkVar;
    }

    @Override // com.google.android.gms.internal.maps.zzbe
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}
