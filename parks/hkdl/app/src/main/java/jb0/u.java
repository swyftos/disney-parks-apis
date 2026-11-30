package jb0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class u extends zzeh implements zzfn {
    private static final u zzb;
    private zzeo zzd = zzeh.zzP();
    private zzeo zze = zzeh.zzP();

    static {
        u uVar = new u();
        zzb = uVar;
        zzeh.zzV(u.class, uVar);
    }

    private u() {
    }

    protected final Object zzg(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzeh.zzS(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzd", r.class, "zze", r.class});
        }
        if (i2 == 3) {
            return new u();
        }
        s sVar = null;
        if (i2 == 4) {
            return new t(sVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
