package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y2 extends AbstractC1071e1 implements J1 {
    private static final Y2 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private InterfaceC1106l1 zzg = AbstractC1071e1.w();
    private int zzh;

    static {
        Y2 y2 = new Y2();
        zzb = y2;
        AbstractC1071e1.C(Y2.class, y2);
    }

    private Y2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zzd", "zze", W2.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new Y2();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new V2(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
