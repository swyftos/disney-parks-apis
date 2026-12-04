package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A3 extends AbstractC1071e1 implements J1 {
    private static final A3 zzb;
    private int zzd;
    private String zze = "";
    private G3 zzf;

    static {
        A3 a3 = new A3();
        zzb = a3;
        AbstractC1071e1.C(A3.class, a3);
    }

    private A3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new A3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new C1177z3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
