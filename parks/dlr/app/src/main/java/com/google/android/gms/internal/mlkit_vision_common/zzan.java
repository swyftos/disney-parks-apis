package com.google.android.gms.internal.mlkit_vision_common;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import kb0.b;
import kb0.d;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzan {
    private final Map zza;
    private final Map zzb;
    private final d zzc;

    zzan(Map map, Map map2, d dVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = dVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final byte[] zza(Object obj) throws b {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new zzak(byteArrayOutputStream, this.zza, this.zzb, this.zzc).zzf(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
