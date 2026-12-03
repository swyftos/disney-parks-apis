package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a4 extends AbstractC1071e1 implements J1 {
    private static final a4 zzb;
    private int zzd;
    private U3 zzj;
    private byte zzk = 2;
    private InterfaceC1101k1 zze = AbstractC1071e1.v();
    private InterfaceC1096j1 zzf = AbstractC1071e1.t();
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";

    static {
        a4 a4Var = new a4();
        zzb = a4Var;
        AbstractC1071e1.C(a4.class, a4Var);
    }

    private a4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new a4();
        }
        Y3 y3 = null;
        if (i2 == 4) {
            return new Z3(y3);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzk = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
