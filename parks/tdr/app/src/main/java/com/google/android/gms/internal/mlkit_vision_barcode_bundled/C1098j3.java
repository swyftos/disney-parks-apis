package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1098j3 extends AbstractC1071e1 implements J1 {
    private static final C1098j3 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C1098j3 c1098j3 = new C1098j3();
        zzb = c1098j3;
        AbstractC1071e1.C(C1098j3.class, c1098j3);
    }

    private C1098j3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C1098j3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new C1093i3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
