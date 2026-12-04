package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U3 extends AbstractC1056b1 implements J1 {
    private static final U3 zzd;
    private byte zze = 2;

    static {
        U3 u3 = new U3();
        zzd = u3;
        AbstractC1071e1.C(U3.class, u3);
    }

    private U3() {
    }

    public static U3 L() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        S3 s3 = null;
        if (i2 == 2) {
            return AbstractC1071e1.z(zzd, "\u0003\u0000", null);
        }
        if (i2 == 3) {
            return new U3();
        }
        if (i2 == 4) {
            return new T3(s3);
        }
        if (i2 == 5) {
            return zzd;
        }
        this.zze = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
