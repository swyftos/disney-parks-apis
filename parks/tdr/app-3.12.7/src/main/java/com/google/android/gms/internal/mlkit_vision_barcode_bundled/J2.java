package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J2 extends AbstractC2860e1 implements J1 {
    private static final J2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        J2 j10 = new J2();
        zzb = j10;
        AbstractC2860e1.C(J2.class, j10);
    }

    private J2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new J2();
        }
        F2 f10 = null;
        if (i11 == 4) {
            return new I2(f10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
