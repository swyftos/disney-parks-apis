package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final class zzcq extends zzbd {
    private final zzcs zza;

    zzcq(zzcs zzcsVar, int i) {
        super(zzcsVar.size(), i);
        this.zza = zzcsVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbd
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}
