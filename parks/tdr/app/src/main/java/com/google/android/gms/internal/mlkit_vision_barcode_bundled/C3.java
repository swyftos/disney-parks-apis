package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C3 extends AbstractC1071e1 implements J1 {
    private static final C3 zzb;
    private int zzd;
    private InterfaceC1106l1 zze = AbstractC1071e1.w();
    private E3 zzf;
    private J2 zzg;

    static {
        C3 c3 = new C3();
        zzb = c3;
        AbstractC1071e1.C(C3.class, c3);
    }

    private C3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", O3.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new B3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
