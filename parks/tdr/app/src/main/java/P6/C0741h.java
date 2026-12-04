package P6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: renamed from: P6.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0741h extends AbstractC1071e1 implements J1 {
    private static final C0741h zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        C0741h c0741h = new C0741h();
        zzb = c0741h;
        AbstractC1071e1.C(C0741h.class, c0741h);
    }

    private C0741h() {
    }

    public static C0740g L() {
        return (C0740g) zzb.m();
    }

    static /* synthetic */ void N(C0741h c0741h, int i) {
        c0741h.zzd |= 1;
        c0741h.zze = i;
    }

    static /* synthetic */ void O(C0741h c0741h, int i) {
        c0741h.zzd |= 2;
        c0741h.zzf = i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C0741h();
        }
        C0735b c0735b = null;
        if (i2 == 4) {
            return new C0740g(c0735b);
        }
        if (i2 == 5) {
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
