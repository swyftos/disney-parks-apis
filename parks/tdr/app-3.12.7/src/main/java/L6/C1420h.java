package L6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: renamed from: L6.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1420h extends AbstractC2860e1 implements J1 {
    private static final C1420h zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        C1420h c1420h = new C1420h();
        zzb = c1420h;
        AbstractC2860e1.C(C1420h.class, c1420h);
    }

    private C1420h() {
    }

    public static C1419g L() {
        return (C1419g) zzb.m();
    }

    static /* synthetic */ void N(C1420h c1420h, int i10) {
        c1420h.zzd |= 1;
        c1420h.zze = i10;
    }

    static /* synthetic */ void O(C1420h c1420h, int i10) {
        c1420h.zzd |= 2;
        c1420h.zzf = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C1420h();
        }
        C1414b c1414b = null;
        if (i11 == 4) {
            return new C1419g(c1414b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int J() {
        return this.zze;
    }

    public final int K() {
        return this.zzf;
    }
}
