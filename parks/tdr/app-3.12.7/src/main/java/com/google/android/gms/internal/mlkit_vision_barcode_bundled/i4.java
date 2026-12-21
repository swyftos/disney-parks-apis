package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class i4 extends AbstractC2860e1 implements J1 {
    private static final i4 zzb;
    private int zzd;
    private C2838a zze;

    static {
        i4 i4Var = new i4();
        zzb = i4Var;
        AbstractC2860e1.C(i4.class, i4Var);
    }

    private i4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new i4();
        }
        g4 g4Var = null;
        if (i11 == 4) {
            return new h4(g4Var);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
