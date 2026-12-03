package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class i4 extends AbstractC1071e1 implements J1 {
    private static final i4 zzb;
    private int zzd;
    private C1049a zze;

    static {
        i4 i4Var = new i4();
        zzb = i4Var;
        AbstractC1071e1.C(i4.class, i4Var);
    }

    private i4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new i4();
        }
        g4 g4Var = null;
        if (i2 == 4) {
            return new h4(g4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
