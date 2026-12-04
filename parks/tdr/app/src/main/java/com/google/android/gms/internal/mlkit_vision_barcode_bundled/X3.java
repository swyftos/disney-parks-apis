package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X3 extends AbstractC1071e1 implements J1 {
    private static final X3 zzb;
    private int zzd;
    private InterfaceC1106l1 zze = AbstractC1071e1.w();
    private String zzf = "";

    static {
        X3 x3 = new X3();
        zzb = x3;
        AbstractC1071e1.C(X3.class, x3);
    }

    private X3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new X3();
        }
        V3 v3 = null;
        if (i2 == 4) {
            return new W3(v3);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
