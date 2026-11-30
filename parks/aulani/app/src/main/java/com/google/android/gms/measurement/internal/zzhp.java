package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzns;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzhp implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zzhh zzb;

    zzhp(zzhh zzhhVar, long j) {
        this.zzb = zzhhVar;
        this.zza = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzhh zzhhVar = this.zzb;
        long j = this.zza;
        zzhhVar.zzd();
        zzhhVar.zzb();
        zzhhVar.zzw();
        zzhhVar.zzr().zzw().zza("Resetting analytics data (FE)");
        zzjw zzjwVarZzk = zzhhVar.zzk();
        zzjwVarZzk.zzd();
        zzjwVarZzk.zzb.zza();
        boolean zZzab = zzhhVar.zzy.zzab();
        zzfl zzflVarZzs = zzhhVar.zzs();
        zzflVarZzs.zzh.zza(j);
        if (!TextUtils.isEmpty(zzflVarZzs.zzs().zzu.zza())) {
            zzflVarZzs.zzu.zza(null);
        }
        if (zzns.zzb() && zzflVarZzs.zzt().zza(zzaq.zzbv)) {
            zzflVarZzs.zzp.zza(0L);
        }
        if (!zzflVarZzs.zzt().zzh()) {
            zzflVarZzs.zzc(!zZzab);
        }
        zzflVarZzs.zzv.zza(null);
        zzflVarZzs.zzw.zza(0L);
        zzflVarZzs.zzx.zza(null);
        zzhhVar.zzh().zzad();
        if (zzns.zzb() && zzhhVar.zzt().zza(zzaq.zzbv)) {
            zzhhVar.zzk().zza.zza();
        }
        zzhhVar.zzc = !zZzab;
        this.zzb.zzh().zza(new AtomicReference<>());
    }
}
