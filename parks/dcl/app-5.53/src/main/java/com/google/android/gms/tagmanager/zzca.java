package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzca implements Runnable {
    private final /* synthetic */ zzby zzahf;
    private final /* synthetic */ long zzahg;
    private final /* synthetic */ String zzahh;
    private final /* synthetic */ zzbz zzahi;

    zzca(zzbz zzbzVar, zzby zzbyVar, long j, String str) {
        this.zzahi = zzbzVar;
        this.zzahf = zzbyVar;
        this.zzahg = j;
        this.zzahh = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzahi.zzahe == null) {
            zzfn zzfnVarZzjq = zzfn.zzjq();
            zzfnVarZzjq.zza(this.zzahi.zzrm, this.zzahf);
            this.zzahi.zzahe = zzfnVarZzjq.zzjr();
        }
        this.zzahi.zzahe.zzb(this.zzahg, this.zzahh);
    }
}
