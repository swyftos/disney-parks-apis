package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import kb0.b;
import kb0.c;
import kb0.g;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzfk implements g {
    private boolean zza = false;
    private boolean zzb = false;
    private c zzc;
    private final zzfg zzd;

    zzfk(zzfg zzfgVar) {
        this.zzd = zzfgVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    private final void zzb() throws b {
        if (this.zza) {
            throw new b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.zza = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final g add(double d) throws IOException, b {
        zzb();
        this.zzd.zza(this.zzc, d, this.zzb);
        return this;
    }

    final void zza(c cVar, boolean z) {
        this.zza = false;
        this.zzc = cVar;
        this.zzb = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final g add(float f) throws IOException, b {
        zzb();
        this.zzd.zzb(this.zzc, f, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final g add(int i) throws IOException, b {
        zzb();
        this.zzd.zzd(this.zzc, i, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final g add(long j) throws IOException, b {
        zzb();
        this.zzd.zze(this.zzc, j, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final g add(String str) throws IOException, b {
        zzb();
        this.zzd.zzc(this.zzc, str, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final g add(boolean z) throws IOException, b {
        zzb();
        this.zzd.zzd(this.zzc, z ? 1 : 0, this.zzb);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final g add(byte[] bArr) throws IOException, b {
        zzb();
        this.zzd.zzc(this.zzc, bArr, this.zzb);
        return this;
    }
}
