package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2864f0 extends AbstractC2860e1 implements J1 {
    private static final C2864f0 zzb;
    private int zzd;
    private int zze;
    private C2944v1 zzg;
    private byte zzh = 2;
    private InterfaceC2895l1 zzf = AbstractC2860e1.w();

    static {
        C2864f0 c2864f0 = new C2864f0();
        zzb = c2864f0;
        AbstractC2860e1.C(C2864f0.class, c2864f0);
    }

    private C2864f0() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", C2854d0.f28598a, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2864f0();
        }
        C2844b0 c2844b0 = null;
        if (i11 == 4) {
            return new C2849c0(c2844b0);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List K() {
        return this.zzf;
    }

    public final int L() {
        int iA = C2859e0.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
