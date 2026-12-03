package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1053a3 extends AbstractC1071e1 implements J1 {
    private static final C1053a3 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        C1053a3 c1053a3 = new C1053a3();
        zzb = c1053a3;
        AbstractC1071e1.C(C1053a3.class, c1053a3);
    }

    private C1053a3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", C1058b3.a, "zzf"});
        }
        if (i2 == 3) {
            return new C1053a3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new Z2(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
