package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R3 extends AbstractC1071e1 implements J1 {
    private static final R3 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        R3 r3 = new R3();
        zzb = r3;
        AbstractC1071e1.C(R3.class, r3);
    }

    private R3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", P3.a, "zzg"});
        }
        if (i2 == 3) {
            return new R3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new Q3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
