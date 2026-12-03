package P6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1106l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class z extends AbstractC1071e1 implements J1 {
    private static final z zzb;
    private int zzd;
    private String zze = "";
    private InterfaceC1106l1 zzf = AbstractC1071e1.w();

    static {
        z zVar = new z();
        zzb = zVar;
        AbstractC1071e1.C(z.class, zVar);
    }

    private z() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", N.class});
        }
        if (i2 == 3) {
            return new z();
        }
        C0735b c0735b = null;
        if (i2 == 4) {
            return new y(c0735b);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
