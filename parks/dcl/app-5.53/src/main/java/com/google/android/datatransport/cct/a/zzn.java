package com.google.android.datatransport.cct.a;

/* JADX INFO: compiled from: com.google.android.datatransport:transport-backend-cct@@2.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzn extends zzy {
    private final zzy.zzc zza;
    private final zzy.zzb zzb;

    /* JADX INFO: compiled from: com.google.android.datatransport:transport-backend-cct@@2.2.0 */
    static final class zza extends zzy.zza {
        private zzy.zzc zza;
        private zzy.zzb zzb;

        zza() {
        }

        @Override // com.google.android.datatransport.cct.a.zzy.zza
        public zzy.zza zza(zzy.zzc zzcVar) {
            this.zza = zzcVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.zzy.zza
        public zzy.zza zza(zzy.zzb zzbVar) {
            this.zzb = zzbVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.zzy.zza
        public zzy zza() {
            return new zzn(this.zza, this.zzb, null);
        }
    }

    /* synthetic */ zzn(zzy.zzc zzcVar, zzy.zzb zzbVar, zzm zzmVar) {
        this.zza = zzcVar;
        this.zzb = zzbVar;
    }

    public boolean equals(Object obj) {
        zzy.zzc zzcVar;
        zzy.zzb zzbVar;
        if (obj == this) {
            return true;
        }
        return (obj instanceof zzy) && ((zzcVar = this.zza) != null ? zzcVar.equals(((zzn) obj).zza) : ((zzn) obj).zza == null) && ((zzbVar = this.zzb) != null ? zzbVar.equals(((zzn) obj).zzb) : ((zzn) obj).zzb == null);
    }

    public int hashCode() {
        zzy.zzc zzcVar = this.zza;
        int iHashCode = ((zzcVar == null ? 0 : zzcVar.hashCode()) ^ 1000003) * 1000003;
        zzy.zzb zzbVar = this.zzb;
        return iHashCode ^ (zzbVar != null ? zzbVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.zza + ", mobileSubtype=" + this.zzb + "}";
    }

    public zzy.zzb zzb() {
        return this.zzb;
    }

    public zzy.zzc zzc() {
        return this.zza;
    }
}
