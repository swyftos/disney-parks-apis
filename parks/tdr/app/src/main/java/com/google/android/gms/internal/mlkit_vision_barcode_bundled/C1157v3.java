package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1157v3 extends AbstractC1071e1 implements J1 {
    private static final C1157v3 zzb;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        C1157v3 c1157v3 = new C1157v3();
        zzb = c1157v3;
        AbstractC1071e1.C(C1157v3.class, c1157v3);
    }

    private C1157v3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", C1147t3.a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C1157v3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new C1152u3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
