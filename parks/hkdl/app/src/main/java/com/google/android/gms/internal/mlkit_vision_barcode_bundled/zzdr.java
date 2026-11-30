package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.couchbase.lite.URLEndpointListenerConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzdr {
    private final Object zza;
    private final int zzb;

    zzdr(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzdr)) {
            return false;
        }
        zzdr zzdrVar = (zzdr) obj;
        return this.zza == zzdrVar.zza && this.zzb == zzdrVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * URLEndpointListenerConfiguration.MAX_PORT) + this.zzb;
    }
}
