package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1075f0 extends AbstractC1071e1 implements J1 {
    private static final C1075f0 zzb;
    private int zzd;
    private int zze;
    private C1155v1 zzg;
    private byte zzh = 2;
    private InterfaceC1106l1 zzf = AbstractC1071e1.w();

    static {
        C1075f0 c1075f0 = new C1075f0();
        zzb = c1075f0;
        AbstractC1071e1.C(C1075f0.class, c1075f0);
    }

    private C1075f0() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", C1065d0.a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C1075f0();
        }
        C1055b0 c1055b0 = null;
        if (i2 == 4) {
            return new C1060c0(c1055b0);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List K() {
        return this.zzf;
    }

    public final int L() {
        int iA = C1070e0.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
