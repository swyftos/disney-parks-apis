package jb0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class x extends zzeh implements zzfn {
    private static final x zzb;

    static {
        x xVar = new x();
        zzb = xVar;
        zzeh.zzV(x.class, xVar);
    }

    private x() {
    }

    protected final Object zzg(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        v vVar = null;
        if (i2 == 2) {
            return zzeh.zzS(zzb, "\u0001\u0000", (Object[]) null);
        }
        if (i2 == 3) {
            return new x();
        }
        if (i2 == 4) {
            return new w(vVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
