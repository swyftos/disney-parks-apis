package sd0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class z extends zzeh implements zzfn {
    private static final z zzb;
    private int zzd;
    private String zze = "";
    private zzeo zzf = zzeh.zzP();

    static {
        z zVar = new z();
        zzb = zVar;
        zzeh.zzV(z.class, zVar);
    }

    private z() {
    }

    protected final Object zzg(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzeh.zzS(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", n0.class});
        }
        if (i2 == 3) {
            return new z();
        }
        b bVar = null;
        if (i2 == 4) {
            return new y(bVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
