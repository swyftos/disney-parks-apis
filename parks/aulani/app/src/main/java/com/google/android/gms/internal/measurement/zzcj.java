package com.google.android.gms.internal.measurement;

import android.content.Context;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzcj extends zzde {
    private final Context zza;
    private final zzdv<zzdr<zzcs>> zzb;

    zzcj(Context context, @Nullable zzdv<zzdr<zzcs>> zzdvVar) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.zza = context;
        this.zzb = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzde
    final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzde
    @Nullable
    final zzdv<zzdr<zzcs>> zzb() {
        return this.zzb;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        return new StringBuilder(String.valueOf(strValueOf).length() + 46 + String.valueOf(strValueOf2).length()).append("FlagsContext{context=").append(strValueOf).append(", hermeticFileOverrides=").append(strValueOf2).append("}").toString();
    }

    public final boolean equals(Object obj) {
        zzdv<zzdr<zzcs>> zzdvVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzde) {
            zzde zzdeVar = (zzde) obj;
            if (this.zza.equals(zzdeVar.zza()) && ((zzdvVar = this.zzb) != null ? zzdvVar.equals(zzdeVar.zzb()) : zzdeVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        zzdv<zzdr<zzcs>> zzdvVar = this.zzb;
        return (zzdvVar == null ? 0 : zzdvVar.hashCode()) ^ iHashCode;
    }
}
