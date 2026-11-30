package com.google.android.gms.internal.mlkit_vision_barcode;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzav {
    private final String zza;
    private final zzat zzb;
    private zzat zzc;

    /* synthetic */ zzav(String str, zzau zzauVar) {
        zzat zzatVar = new zzat();
        this.zzb = zzatVar;
        this.zzc = zzatVar;
        str.getClass();
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzat zzatVar = this.zzb.zzb;
        String str = C4Constants.LogDomain.DEFAULT;
        while (zzatVar != null) {
            Object obj = zzatVar.zza;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzatVar = zzatVar.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzav zza(Object obj) {
        zzat zzatVar = new zzat();
        this.zzc.zzb = zzatVar;
        this.zzc = zzatVar;
        zzatVar.zza = obj;
        return this;
    }
}
