package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q2 extends AbstractC1071e1 implements J1 {
    private static final Q2 zzb;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        Q2 q2 = new Q2();
        zzb = q2;
        AbstractC1071e1.C(Q2.class, q2);
    }

    private Q2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", P2.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new Q2();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new O2(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
