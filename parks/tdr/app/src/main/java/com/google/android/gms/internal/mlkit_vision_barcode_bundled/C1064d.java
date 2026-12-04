package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1064d extends AbstractC1071e1 implements J1 {
    private static final C1064d zzb;
    private int zzd;
    private int zze = 4369;
    private String zzf = "";

    static {
        C1064d c1064d = new C1064d();
        zzb = c1064d;
        AbstractC1071e1.C(C1064d.class, c1064d);
    }

    private C1064d() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", b4.a, "zzf"});
        }
        if (i2 == 3) {
            return new C1064d();
        }
        C1054b c1054b = null;
        if (i2 == 4) {
            return new C1059c(c1054b);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
