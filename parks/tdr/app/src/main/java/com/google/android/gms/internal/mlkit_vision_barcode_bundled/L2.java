package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L2 extends AbstractC1071e1 implements J1 {
    private static final L2 zzb;
    private int zzd;
    private int zze = -1;

    static {
        L2 l2 = new L2();
        zzb = l2;
        AbstractC1071e1.C(L2.class, l2);
    }

    private L2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new L2();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new K2(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
