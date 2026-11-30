package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzey implements Runnable {
    private final /* synthetic */ int zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ Object zzc;
    private final /* synthetic */ Object zzd;
    private final /* synthetic */ Object zze;
    private final /* synthetic */ zzez zzf;

    zzey(zzez zzezVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.zzf = zzezVar;
        this.zza = i;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfl zzflVarZzc = this.zzf.zzy.zzc();
        if (!zzflVarZzc.zzz()) {
            this.zzf.zza(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (this.zzf.zza == 0) {
            if (this.zzf.zzt().zzg()) {
                zzez zzezVar = this.zzf;
                zzezVar.zzu();
                zzezVar.zza = 'C';
            } else {
                zzez zzezVar2 = this.zzf;
                zzezVar2.zzu();
                zzezVar2.zza = 'c';
            }
        }
        if (this.zzf.zzb < 0) {
            zzez zzezVar3 = this.zzf;
            zzezVar3.zzb = zzezVar3.zzt().zzf();
        }
        char cCharAt = "01VDIWEA?".charAt(this.zza);
        char c = this.zzf.zza;
        long j = this.zzf.zzb;
        String strZza = zzez.zza(true, this.zzb, this.zzc, this.zzd, this.zze);
        String string = new StringBuilder(String.valueOf(strZza).length() + 24).append("2").append(cCharAt).append(c).append(j).append(":").append(strZza).toString();
        if (string.length() > 1024) {
            string = this.zzb.substring(0, 1024);
        }
        zzflVarZzc.zzb.zza(string, 1L);
    }
}
