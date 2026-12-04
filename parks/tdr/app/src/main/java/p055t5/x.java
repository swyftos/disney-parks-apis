package p055t5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class x extends AbstractC1071e1 implements J1 {
    private static final x zzb;

    static {
        x xVar = new x();
        zzb = xVar;
        AbstractC1071e1.C(x.class, xVar);
    }

    private x() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        v vVar = null;
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0000", null);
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
