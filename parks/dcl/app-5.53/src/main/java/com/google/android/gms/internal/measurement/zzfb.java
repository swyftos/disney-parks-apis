package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class zzfb {
    private static volatile boolean zza = false;
    private static boolean zzb = true;
    private static volatile zzfb zzc;
    private static volatile zzfb zzd;
    private static final zzfb zze = new zzfb(true);
    private final Map<zza, zzfo.zzd<?, ?>> zzf;

    public static zzfb zza() {
        zzfb zzfbVar;
        zzfb zzfbVar2 = zzc;
        if (zzfbVar2 != null) {
            return zzfbVar2;
        }
        synchronized (zzfb.class) {
            try {
                zzfbVar = zzc;
                if (zzfbVar == null) {
                    zzfbVar = zze;
                    zzc = zzfbVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzfbVar;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
    static final class zza {
        private final Object zza;
        private final int zzb;

        zza(Object obj, int i) {
            this.zza = obj;
            this.zzb = i;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.zza) * 65535) + this.zzb;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.zza == zzaVar.zza && this.zzb == zzaVar.zzb;
        }
    }

    public static zzfb zzb() {
        zzfb zzfbVar = zzd;
        if (zzfbVar != null) {
            return zzfbVar;
        }
        synchronized (zzfb.class) {
            try {
                zzfb zzfbVar2 = zzd;
                if (zzfbVar2 != null) {
                    return zzfbVar2;
                }
                zzfb zzfbVarZza = zzfn.zza(zzfb.class);
                zzd = zzfbVarZza;
                return zzfbVarZza;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <ContainingType extends zzgw> zzfo.zzd<ContainingType, ?> zza(ContainingType containingtype, int i) {
        return (zzfo.zzd) this.zzf.get(new zza(containingtype, i));
    }

    zzfb() {
        this.zzf = new HashMap();
    }

    private zzfb(boolean z) {
        this.zzf = Collections.EMPTY_MAP;
    }
}
