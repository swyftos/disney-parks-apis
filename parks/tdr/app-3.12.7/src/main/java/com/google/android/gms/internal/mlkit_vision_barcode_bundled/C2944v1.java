package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2944v1 extends AbstractC2860e1 implements J1 {
    private static final C2944v1 zzb;
    private int zzd;
    private U3 zzi;
    private C2944v1 zzj;
    private i4 zzk;
    private byte zzl = 2;
    private String zze = "";
    private InterfaceC2895l1 zzf = AbstractC2860e1.w();
    private InterfaceC2895l1 zzg = AbstractC2860e1.w();
    private InterfaceC2895l1 zzh = AbstractC2860e1.w();

    static {
        C2944v1 c2944v1 = new C2944v1();
        zzb = c2944v1;
        AbstractC2860e1.C(C2944v1.class, c2944v1);
        AbstractC2860e1.o(U3.L(), c2944v1, c2944v1, null, 12208774, C2.f27757l, C2944v1.class);
    }

    private C2944v1() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", C2961y3.class, "zzh", C2961y3.class, "zzg", X3.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C2944v1();
        }
        C2953x0 c2953x0 = null;
        if (i11 == 4) {
            return new X0(c2953x0);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
