package L6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B extends AbstractC2860e1 implements J1 {
    private static final B zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        B b10 = new B();
        zzb = b10;
        AbstractC2860e1.C(B.class, b10);
    }

    private B() {
    }

    public static B Q() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new B();
        }
        C1414b c1414b = null;
        if (i11 == 4) {
            return new A(c1414b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final int J() {
        return this.zzg;
    }

    public final int K() {
        return this.zzh;
    }

    public final int L() {
        return this.zzi;
    }

    public final int M() {
        return this.zzf;
    }

    public final int N() {
        return this.zzj;
    }

    public final int O() {
        return this.zze;
    }

    public final boolean R() {
        return this.zzk;
    }
}
