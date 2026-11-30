package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzhb {
    private final zzhi zza;
    private final byte[] zzb;

    private zzhb(int i) {
        byte[] bArr = new byte[i];
        this.zzb = bArr;
        this.zza = zzhi.zza(bArr);
    }

    public final zzgt zza() {
        this.zza.zzb();
        return new zzhd(this.zzb);
    }

    public final zzhi zzb() {
        return this.zza;
    }

    /* synthetic */ zzhb(int i, zzgs zzgsVar) {
        this(i);
    }
}
