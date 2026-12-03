package p055t5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1106l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class u extends AbstractC1071e1 implements J1 {
    private static final u zzb;
    private InterfaceC1106l1 zzd = AbstractC1071e1.w();
    private InterfaceC1106l1 zze = AbstractC1071e1.w();

    static {
        u uVar = new u();
        zzb = uVar;
        AbstractC1071e1.C(u.class, uVar);
    }

    private u() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzd", r.class, "zze", r.class});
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
