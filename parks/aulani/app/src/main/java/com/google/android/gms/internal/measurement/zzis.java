package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class zzis {
    private static final zzho zza = zzho.zza();
    private zzgt zzb;
    private volatile zzjj zzc;
    private volatile zzgt zzd;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzis)) {
            return false;
        }
        zzis zzisVar = (zzis) obj;
        zzjj zzjjVar = this.zzc;
        zzjj zzjjVar2 = zzisVar.zzc;
        if (zzjjVar == null && zzjjVar2 == null) {
            return zzc().equals(zzisVar.zzc());
        }
        if (zzjjVar != null && zzjjVar2 != null) {
            return zzjjVar.equals(zzjjVar2);
        }
        if (zzjjVar != null) {
            return zzjjVar.equals(zzisVar.zzb(zzjjVar.h_()));
        }
        return zzb(zzjjVar2.h_()).equals(zzjjVar2);
    }

    private final zzjj zzb(zzjj zzjjVar) {
        if (this.zzc == null) {
            synchronized (this) {
                if (this.zzc == null) {
                    try {
                        this.zzc = zzjjVar;
                        this.zzd = zzgt.zza;
                    } catch (zzij unused) {
                        this.zzc = zzjjVar;
                        this.zzd = zzgt.zza;
                    }
                }
            }
        }
        return this.zzc;
    }

    public final zzjj zza(zzjj zzjjVar) {
        zzjj zzjjVar2 = this.zzc;
        this.zzb = null;
        this.zzd = null;
        this.zzc = zzjjVar;
        return zzjjVar2;
    }

    public final int zzb() {
        if (this.zzd != null) {
            return this.zzd.zza();
        }
        if (this.zzc != null) {
            return this.zzc.zzbm();
        }
        return 0;
    }

    public final zzgt zzc() {
        if (this.zzd != null) {
            return this.zzd;
        }
        synchronized (this) {
            if (this.zzd != null) {
                return this.zzd;
            }
            if (this.zzc == null) {
                this.zzd = zzgt.zza;
            } else {
                this.zzd = this.zzc.zzbh();
            }
            return this.zzd;
        }
    }
}
