package P6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: renamed from: P6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0738e extends AbstractC1071e1 implements J1 {
    private static final C0738e zzb;
    private int zzd;
    private int zze;
    private D0 zzf = D0.b;

    static {
        C0738e c0738e = new C0738e();
        zzb = c0738e;
        AbstractC1071e1.C(C0738e.class, c0738e);
    }

    private C0738e() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C0738e();
        }
        C0735b c0735b = null;
        if (i2 == 4) {
            return new C0737d(c0735b);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
