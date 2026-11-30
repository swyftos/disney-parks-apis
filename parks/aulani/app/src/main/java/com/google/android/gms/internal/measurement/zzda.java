package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzda extends zzcw<Boolean> {
    zzda(zzdf zzdfVar, String str, Boolean bool, boolean z) {
        super(zzdfVar, str, bool, z, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcw
    final /* synthetic */ Boolean zza(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (zzcf.zzb.matcher(str).matches()) {
                return true;
            }
            if (zzcf.zzc.matcher(str).matches()) {
                return false;
            }
        }
        String strZzb = super.zzb();
        String strValueOf = String.valueOf(obj);
        Log.e("PhenotypeFlag", new StringBuilder(String.valueOf(strZzb).length() + 28 + String.valueOf(strValueOf).length()).append("Invalid boolean value for ").append(strZzb).append(": ").append(strValueOf).toString());
        return null;
    }
}
