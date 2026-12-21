package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzei implements Comparator<zzeg> {
    zzei() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzeg zzegVar, zzeg zzegVar2) {
        zzeg zzegVar3 = zzegVar;
        zzeg zzegVar4 = zzegVar2;
        zzel zzelVar = (zzel) zzegVar3.iterator();
        zzel zzelVar2 = (zzel) zzegVar4.iterator();
        while (zzelVar.hasNext() && zzelVar2.hasNext()) {
            int iCompare = Integer.compare(zzeg.zzb(zzelVar.zza()), zzeg.zzb(zzelVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzegVar3.zza(), zzegVar4.zza());
    }
}
