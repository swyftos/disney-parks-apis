package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
public final class zzen<V> {
    private static final Object zzf = new Object();
    private final String zza;
    private final zzel<V> zzb;
    private final V zzc;
    private final V zzd;
    private final Object zze;
    private volatile V zzg;
    private volatile V zzh;

    private zzen(String str, V v, V v2, zzel<V> zzelVar) {
        this.zze = new Object();
        this.zzg = null;
        this.zzh = null;
        this.zza = str;
        this.zzc = v;
        this.zzd = v2;
        this.zzb = zzelVar;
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
        if (zzek.zza == null) {
            return this.zzc;
        }
        synchronized (zzf) {
            try {
                if (zzx.zza()) {
                    return this.zzh == null ? this.zzc : this.zzh;
                }
                try {
                    for (zzen zzenVar : zzaq.zzct) {
                        if (zzx.zza()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        V vZza = null;
                        try {
                            zzel<V> zzelVar = zzenVar.zzb;
                            if (zzelVar != null) {
                                vZza = zzelVar.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (zzf) {
                            zzenVar.zzh = vZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                zzel<V> zzelVar2 = this.zzb;
                if (zzelVar2 == null) {
                    return this.zzc;
                }
                try {
                    return zzelVar2.zza();
                } catch (IllegalStateException unused3) {
                    return this.zzc;
                } catch (SecurityException unused4) {
                    return this.zzc;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
