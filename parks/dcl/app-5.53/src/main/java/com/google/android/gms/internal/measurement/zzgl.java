package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzgl extends zzgg {
    private zzgl() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.zzgg
    final <L> List<L> zza(Object obj, long j) {
        zzfx zzfxVarZzc = zzc(obj, j);
        if (zzfxVarZzc.zza()) {
            return zzfxVarZzc;
        }
        int size = zzfxVarZzc.size();
        zzfx zzfxVarZza = zzfxVarZzc.zza(size == 0 ? 10 : size << 1);
        zzin.zza(obj, j, zzfxVarZza);
        return zzfxVarZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg
    final void zzb(Object obj, long j) {
        zzc(obj, j).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzgg
    final <E> void zza(Object obj, Object obj2, long j) {
        zzfx zzfxVarZzc = zzc(obj, j);
        zzfx zzfxVarZzc2 = zzc(obj2, j);
        int size = zzfxVarZzc.size();
        int size2 = zzfxVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzfxVarZzc.zza()) {
                zzfxVarZzc = zzfxVarZzc.zza(size2 + size);
            }
            zzfxVarZzc.addAll(zzfxVarZzc2);
        }
        if (size > 0) {
            zzfxVarZzc2 = zzfxVarZzc;
        }
        zzin.zza(obj, j, zzfxVarZzc2);
    }

    private static <E> zzfx<E> zzc(Object obj, long j) {
        return (zzfx) zzin.zzf(obj, j);
    }
}
