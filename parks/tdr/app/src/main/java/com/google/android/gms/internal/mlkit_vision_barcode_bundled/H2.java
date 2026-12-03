package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H2 extends AbstractC1071e1 implements J1 {
    private static final H2 zzb;
    private int zzd;
    private int zze;
    private O3 zzf;
    private A3 zzg;
    private C3 zzh;

    static {
        H2 h2 = new H2();
        zzb = h2;
        AbstractC1071e1.C(H2.class, h2);
    }

    private H2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzd", "zze", C1088h3.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new H2();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new G2(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
