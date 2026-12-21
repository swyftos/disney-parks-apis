package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f4 extends AbstractC2860e1 implements J1 {
    private static final f4 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private U3 zzg;
    private byte zzh = 2;

    static {
        f4 f4Var = new f4();
        zzb = f4Var;
        AbstractC2860e1.C(f4.class, f4Var);
        AbstractC2860e1.o(U3.L(), f4Var, f4Var, null, 13258261, C2.f27757l, f4.class);
    }

    private f4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new f4();
        }
        d4 d4Var = null;
        if (i11 == 4) {
            return new e4(d4Var);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
