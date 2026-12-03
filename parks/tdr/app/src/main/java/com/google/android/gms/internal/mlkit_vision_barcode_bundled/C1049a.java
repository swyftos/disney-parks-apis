package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1049a extends AbstractC1071e1 implements J1 {
    private static final C1049a zzb;
    private int zzd;
    private C1064d zze;
    private boolean zzf;

    static {
        C1049a c1049a = new C1049a();
        zzb = c1049a;
        AbstractC1071e1.C(C1049a.class, c1049a);
    }

    private C1049a() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C1049a();
        }
        j4 j4Var = null;
        if (i2 == 4) {
            return new k4(j4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
