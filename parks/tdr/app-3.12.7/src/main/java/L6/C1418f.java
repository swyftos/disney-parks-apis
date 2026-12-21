package L6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: renamed from: L6.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1418f extends AbstractC2860e1 implements J1 {
    private static final C1418f zzb;
    private InterfaceC2895l1 zzd = AbstractC2860e1.w();

    static {
        C1418f c1418f = new C1418f();
        zzb = c1418f;
        AbstractC2860e1.C(C1418f.class, c1418f);
    }

    private C1418f() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C1417e.class});
        }
        if (i11 == 3) {
            return new C1418f();
        }
        C1414b c1414b = null;
        if (i11 == 4) {
            return new C1415c(c1414b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
