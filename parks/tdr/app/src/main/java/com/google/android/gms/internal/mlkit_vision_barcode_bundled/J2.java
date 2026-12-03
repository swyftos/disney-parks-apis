package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J2 extends AbstractC1071e1 implements J1 {
    private static final J2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        J2 j2 = new J2();
        zzb = j2;
        AbstractC1071e1.C(J2.class, j2);
    }

    private J2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new J2();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new I2(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
