package com.google.android.gms.internal.mlkit_code_scanner;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import kb0.b;
import kb0.d;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class zzam {
    private final Map zza;
    private final Map zzb;
    private final d zzc;

    zzam(Map map, Map map2, d dVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = dVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final byte[] zza(Object obj) throws b {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new zzaj(byteArrayOutputStream, this.zza, this.zzb, this.zzc).zzf(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
