package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzdi<T> implements zzdg<T> {
    volatile zzdg<T> zza;
    volatile boolean zzb;
    T zzc;

    zzdi(zzdg<T> zzdgVar) {
        zzdgVar.getClass();
        this.zza = zzdgVar;
    }

    public final String toString() {
        Object string = this.zza;
        if (string == null) {
            String strValueOf = String.valueOf(this.zzc);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.auth.zzdg
    public final T zza() {
        if (!this.zzb) {
            synchronized (this) {
                try {
                    if (!this.zzb) {
                        zzdg<T> zzdgVar = this.zza;
                        zzdgVar.getClass();
                        T tZza = zzdgVar.zza();
                        this.zzc = tZza;
                        this.zzb = true;
                        this.zza = null;
                        return tZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzc;
    }
}
