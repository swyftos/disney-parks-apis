package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzka implements Runnable {
    long zza;
    long zzb;
    final /* synthetic */ zzkb zzc;

    zzka(zzkb zzkbVar, long j, long j2) {
        this.zzc = zzkbVar;
        this.zza = j;
        this.zzb = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzq().zza(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.zzkd
            private final zzka zza;

            {
                this.zza = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzka zzkaVar = this.zza;
                zzkb zzkbVar = zzkaVar.zzc;
                long j = zzkaVar.zza;
                long j2 = zzkaVar.zzb;
                zzkbVar.zza.zzd();
                zzkbVar.zza.zzr().zzw().zza("Application going to the background");
                boolean z = true;
                if (zzkbVar.zza.zzt().zza(zzaq.zzcc)) {
                    zzkbVar.zza.zzs().zzr.zza(true);
                }
                Bundle bundle = new Bundle();
                if (!zzkbVar.zza.zzt().zzj().booleanValue()) {
                    zzkbVar.zza.zzb.zzb(j2);
                    if (zzkbVar.zza.zzt().zza(zzaq.zzbr)) {
                        bundle.putLong("_et", zzkbVar.zza.zza(j2));
                        zzin.zza(zzkbVar.zza.zzi().zza(true), bundle, true);
                    } else {
                        z = false;
                    }
                    zzkbVar.zza.zza(false, z, j2);
                }
                zzkbVar.zza.zzf().zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_ab", j, bundle);
            }
        });
    }
}
