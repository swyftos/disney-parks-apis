package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final class zzfu {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final zzfu zzb = new zzfu();
    private final ConcurrentMap zzd = new ConcurrentHashMap();
    private final zzgf zzc = new zzfe();

    private zzfu() {
    }

    public static zzfu zza() {
        return zzb;
    }

    public final zzge zzb(Class cls) {
        zzep.zzc(cls, "messageType");
        zzge zzgeVarZza = (zzge) this.zzd.get(cls);
        if (zzgeVarZza == null) {
            zzgeVarZza = this.zzc.zza(cls);
            zzep.zzc(cls, "messageType");
            zzge zzgeVar = (zzge) this.zzd.putIfAbsent(cls, zzgeVarZza);
            if (zzgeVar != null) {
                return zzgeVar;
            }
        }
        return zzgeVarZza;
    }
}
