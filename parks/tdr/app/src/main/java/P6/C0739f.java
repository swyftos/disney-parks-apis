package P6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1106l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: renamed from: P6.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0739f extends AbstractC1071e1 implements J1 {
    private static final C0739f zzb;
    private InterfaceC1106l1 zzd = AbstractC1071e1.w();

    static {
        C0739f c0739f = new C0739f();
        zzb = c0739f;
        AbstractC1071e1.C(C0739f.class, c0739f);
    }

    private C0739f() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C0738e.class});
        }
        if (i2 == 3) {
            return new C0739f();
        }
        C0735b c0735b = null;
        if (i2 == 4) {
            return new C0736c(c0735b);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
