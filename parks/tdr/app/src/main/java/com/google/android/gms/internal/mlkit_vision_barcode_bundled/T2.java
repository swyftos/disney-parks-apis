package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T2 extends AbstractC1071e1 implements J1 {
    private static final T2 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh = 2;

    static {
        T2 t2 = new T2();
        zzb = t2;
        AbstractC1071e1.C(T2.class, t2);
    }

    private T2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", S2.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new T2();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new R2(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
