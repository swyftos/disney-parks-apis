package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import lc0.b;
import lc0.c;
import lc0.g;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzfk implements g {
    private boolean zza = false;
    private boolean zzb = false;
    private c zzc;
    private final zzfg zzd;

    zzfk(zzfg zzfgVar) {
        this.zzd = zzfgVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lc0.b */
    private final void zzb() throws b {
        if (this.zza) {
            throw new b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.zza = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lc0.b */
    public final g add(double d) throws b, IOException {
        zzb();
        this.zzd.zza(this.zzc, d, this.zzb);
        return this;
    }

    final void zza(c cVar, boolean z) {
        this.zza = false;
        this.zzc = cVar;
        this.zzb = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lc0.b */
    public final g add(float f) throws b, IOException {
        zzb();
        this.zzd.zzb(this.zzc, f, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lc0.b */
    public final g add(int i) throws b, IOException {
        zzb();
        this.zzd.zzd(this.zzc, i, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lc0.b */
    public final g add(long j) throws b, IOException {
        zzb();
        this.zzd.zze(this.zzc, j, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lc0.b */
    public final g add(String str) throws b, IOException {
        zzb();
        this.zzd.zzc(this.zzc, str, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lc0.b */
    public final g add(boolean z) throws b, IOException {
        zzb();
        this.zzd.zzd(this.zzc, z ? 1 : 0, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lc0.b */
    public final g add(byte[] bArr) throws b, IOException {
        zzb();
        this.zzd.zzc(this.zzc, bArr, this.zzb);
        return this;
    }
}
