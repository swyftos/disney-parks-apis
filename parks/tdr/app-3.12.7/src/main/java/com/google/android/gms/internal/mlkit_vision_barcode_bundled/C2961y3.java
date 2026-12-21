package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2961y3 extends AbstractC2860e1 implements J1 {
    private static final C2961y3 zzb;
    private int zzd;
    private int zzg;
    private f4 zzh;
    private a4 zzi;
    private U3 zzj;
    private int zzk;
    private byte zzm = 2;
    private int zze = 17;
    private InterfaceC2895l1 zzf = AbstractC2860e1.w();
    private InterfaceC2895l1 zzl = AbstractC2860e1.w();

    static {
        C2961y3 c2961y3 = new C2961y3();
        zzb = c2961y3;
        AbstractC2860e1.C(C2961y3.class, c2961y3);
    }

    private C2961y3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", X2.f27910a, "zzf", C2873h.class, "zzg", "zzh", "zzi", "zzk", "zzl", C2888k.class, "zzj"});
        }
        if (i11 == 3) {
            return new C2961y3();
        }
        W1 w10 = null;
        if (i11 == 4) {
            return new C2950w2(w10);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
