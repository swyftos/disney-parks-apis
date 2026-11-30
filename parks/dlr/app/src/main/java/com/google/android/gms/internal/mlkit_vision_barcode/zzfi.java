package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.HashMap;
import java.util.Map;
import kb0.d;
import kb0.f;
import lb0.b;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzfi implements b {
    public static final /* synthetic */ int zza = 0;
    private static final d zzb = new d() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzfh
        /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
        public final void encode(Object obj, Object obj2) throws kb0.b {
            int i = zzfi.zza;
            throw new kb0.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private final d zze = zzb;

    public final /* bridge */ /* synthetic */ b registerEncoder(Class cls, d dVar) {
        this.zzc.put(cls, dVar);
        this.zzd.remove(cls);
        return this;
    }

    public final zzfj zza() {
        return new zzfj(new HashMap(this.zzc), new HashMap(this.zzd), this.zze);
    }

    public final /* bridge */ /* synthetic */ b registerEncoder(Class cls, f fVar) {
        this.zzd.put(cls, fVar);
        this.zzc.remove(cls);
        return this;
    }
}
