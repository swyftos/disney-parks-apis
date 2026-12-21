package L6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D extends AbstractC2860e1 implements J1 {
    private static final D zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private B zzj;
    private B zzk;

    static {
        D d10 = new D();
        zzb = d10;
        AbstractC2860e1.C(D.class, d10);
    }

    private D() {
    }

    public static D M() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new D();
        }
        C1414b c1414b = null;
        if (i11 == 4) {
            return new C(c1414b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final B J() {
        B b10 = this.zzk;
        return b10 == null ? B.Q() : b10;
    }

    public final B K() {
        B b10 = this.zzj;
        return b10 == null ? B.Q() : b10;
    }

    public final String N() {
        return this.zzf;
    }

    public final String O() {
        return this.zzg;
    }

    public final String P() {
        return this.zzh;
    }

    public final String Q() {
        return this.zzi;
    }

    public final String R() {
        return this.zze;
    }
}
