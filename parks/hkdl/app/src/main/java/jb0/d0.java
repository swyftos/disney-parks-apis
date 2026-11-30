package jb0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class d0 extends zzeh implements zzfn {
    private static final d0 zzb;

    static {
        d0 d0Var = new d0();
        zzb = d0Var;
        zzeh.zzV(d0.class, d0Var);
    }

    private d0() {
    }

    protected final Object zzg(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        b0 b0Var = null;
        if (i2 == 2) {
            return zzeh.zzS(zzb, "\u0001\u0000", (Object[]) null);
        }
        if (i2 == 3) {
            return new d0();
        }
        if (i2 == 4) {
            return new c0(b0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
