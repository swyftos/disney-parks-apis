package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzeo<V> {
    private static final Object zzf = new Object();
    private final String zza;
    private final zzem<V> zzb;
    private final V zzc;
    private final V zzd;
    private final Object zze;
    private volatile V zzg;
    private volatile V zzh;

    private zzeo(String str, V v, V v2, zzem<V> zzemVar) {
        this.zze = new Object();
        this.zzg = null;
        this.zzh = null;
        this.zza = str;
        this.zzc = v;
        this.zzd = v2;
        this.zzb = zzemVar;
    }

    public final String zza() {
        return this.zza;
    }

    public final V zza(V v) {
        synchronized (this.zze) {
        }
        if (v != null) {
            return v;
        }
        if (zzep.zza == null) {
            return this.zzc;
        }
        zzx zzxVar = zzep.zza;
        synchronized (zzf) {
            if (zzx.zza()) {
                return this.zzh == null ? this.zzc : this.zzh;
            }
            try {
                for (zzeo zzeoVar : zzaq.zzct) {
                    if (zzx.zza()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    V vZza = null;
                    try {
                        zzem<V> zzemVar = zzeoVar.zzb;
                        if (zzemVar != null) {
                            vZza = zzemVar.zza();
                        }
                    } catch (IllegalStateException unused) {
                    }
                    synchronized (zzf) {
                        zzeoVar.zzh = vZza;
                    }
                }
            } catch (SecurityException unused2) {
            }
            zzem<V> zzemVar2 = this.zzb;
            if (zzemVar2 == null) {
                zzx zzxVar2 = zzep.zza;
                return this.zzc;
            }
            try {
                return zzemVar2.zza();
            } catch (IllegalStateException unused3) {
                zzx zzxVar3 = zzep.zza;
                return this.zzc;
            } catch (SecurityException unused4) {
                zzx zzxVar4 = zzep.zza;
                return this.zzc;
            }
        }
    }
}
