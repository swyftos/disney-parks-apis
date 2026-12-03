package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1172y3 extends AbstractC1071e1 implements J1 {
    private static final C1172y3 zzb;
    private int zzd;
    private int zzg;
    private f4 zzh;
    private a4 zzi;
    private U3 zzj;
    private int zzk;
    private byte zzm = 2;
    private int zze = 17;
    private InterfaceC1106l1 zzf = AbstractC1071e1.w();
    private InterfaceC1106l1 zzl = AbstractC1071e1.w();

    static {
        C1172y3 c1172y3 = new C1172y3();
        zzb = c1172y3;
        AbstractC1071e1.C(C1172y3.class, c1172y3);
    }

    private C1172y3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", X2.a, "zzf", C1084h.class, "zzg", "zzh", "zzi", "zzk", "zzl", C1099k.class, "zzj"});
        }
        if (i2 == 3) {
            return new C1172y3();
        }
        W1 w1 = null;
        if (i2 == 4) {
            return new C1161w2(w1);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
