package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class X3 extends AbstractC2860e1 implements J1 {
    private static final X3 zzb;
    private int zzd;
    private InterfaceC2895l1 zze = AbstractC2860e1.w();
    private String zzf = "";

    static {
        X3 x10 = new X3();
        zzb = x10;
        AbstractC2860e1.C(X3.class, x10);
    }

    private X3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new X3();
        }
        V3 v10 = null;
        if (i11 == 4) {
            return new W3(v10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
