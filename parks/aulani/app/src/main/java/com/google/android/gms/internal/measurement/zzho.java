package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class zzho {
    private static volatile boolean zza = false;
    private static boolean zzb = true;
    private static volatile zzho zzc;
    private static volatile zzho zzd;
    private static final zzho zze = new zzho(true);
    private final Map<zza, zzib.zzd<?, ?>> zzf;

    public static zzho zza() {
        zzho zzhoVar;
        zzho zzhoVar2 = zzc;
        if (zzhoVar2 != null) {
            return zzhoVar2;
        }
        synchronized (zzho.class) {
            zzhoVar = zzc;
            if (zzhoVar == null) {
                zzhoVar = zze;
                zzc = zzhoVar;
            }
        }
        return zzhoVar;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
    static final class zza {
        private final Object zza;
        private final int zzb;

        zza(Object obj, int i) {
            this.zza = obj;
            this.zzb = i;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.zza) * RtpPacket.MAX_SEQUENCE_NUMBER) + this.zzb;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.zza == zzaVar.zza && this.zzb == zzaVar.zzb;
        }
    }

    public static zzho zzb() {
        zzho zzhoVar = zzd;
        if (zzhoVar != null) {
            return zzhoVar;
        }
        synchronized (zzho.class) {
            zzho zzhoVar2 = zzd;
            if (zzhoVar2 != null) {
                return zzhoVar2;
            }
            zzho zzhoVarZza = zzia.zza(zzho.class);
            zzd = zzhoVarZza;
            return zzhoVarZza;
        }
    }

    public final <ContainingType extends zzjj> zzib.zzd<ContainingType, ?> zza(ContainingType containingtype, int i) {
        return (zzib.zzd) this.zzf.get(new zza(containingtype, i));
    }

    zzho() {
        this.zzf = new HashMap();
    }

    private zzho(boolean z) {
        this.zzf = Collections.emptyMap();
    }
}
