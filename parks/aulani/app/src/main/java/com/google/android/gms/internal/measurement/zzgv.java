package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzgv implements Comparator<zzgt> {
    zzgv() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzgt zzgtVar, zzgt zzgtVar2) {
        zzgt zzgtVar3 = zzgtVar;
        zzgt zzgtVar4 = zzgtVar2;
        zzgy zzgyVar = (zzgy) zzgtVar3.iterator();
        zzgy zzgyVar2 = (zzgy) zzgtVar4.iterator();
        while (zzgyVar.hasNext() && zzgyVar2.hasNext()) {
            int iCompare = Integer.compare(zzgt.zzb(zzgyVar.zza()), zzgt.zzb(zzgyVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzgtVar3.zza(), zzgtVar4.zza());
    }
}
