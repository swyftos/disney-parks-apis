package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2842a3 extends AbstractC2860e1 implements J1 {
    private static final C2842a3 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        C2842a3 c2842a3 = new C2842a3();
        zzb = c2842a3;
        AbstractC2860e1.C(C2842a3.class, c2842a3);
    }

    private C2842a3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", C2847b3.f27927a, "zzf"});
        }
        if (i11 == 3) {
            return new C2842a3();
        }
        F2 f10 = null;
        if (i11 == 4) {
            return new Z2(f10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
