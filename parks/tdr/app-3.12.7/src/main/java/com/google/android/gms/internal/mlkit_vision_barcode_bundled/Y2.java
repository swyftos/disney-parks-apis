package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Y2 extends AbstractC2860e1 implements J1 {
    private static final Y2 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private InterfaceC2895l1 zzg = AbstractC2860e1.w();
    private int zzh;

    static {
        Y2 y10 = new Y2();
        zzb = y10;
        AbstractC2860e1.C(Y2.class, y10);
    }

    private Y2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zzd", "zze", W2.f27909a, "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new Y2();
        }
        F2 f10 = null;
        if (i11 == 4) {
            return new V2(f10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
