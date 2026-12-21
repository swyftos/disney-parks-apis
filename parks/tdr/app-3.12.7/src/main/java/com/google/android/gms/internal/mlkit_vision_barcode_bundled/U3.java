package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U3 extends AbstractC2845b1 implements J1 {
    private static final U3 zzd;
    private byte zze = 2;

    static {
        U3 u10 = new U3();
        zzd = u10;
        AbstractC2860e1.C(U3.class, u10);
    }

    private U3() {
    }

    public static U3 L() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zze);
        }
        S3 s10 = null;
        if (i11 == 2) {
            return AbstractC2860e1.z(zzd, "\u0003\u0000", null);
        }
        if (i11 == 3) {
            return new U3();
        }
        if (i11 == 4) {
            return new T3(s10);
        }
        if (i11 == 5) {
            return zzd;
        }
        this.zze = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
