package L6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2864f0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2874h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2894l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F extends AbstractC2860e1 implements J1 {
    private static final F zzb;
    private int zzd;
    private C2874h0 zze;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";
    private InterfaceC2895l1 zzh = AbstractC2860e1.w();
    private InterfaceC2895l1 zzi = AbstractC2860e1.w();
    private InterfaceC2895l1 zzj = AbstractC2860e1.w();
    private InterfaceC2895l1 zzk = AbstractC2860e1.w();
    private String zzl = "";

    static {
        F f10 = new F();
        zzb = f10;
        AbstractC2860e1.C(F.class, f10);
    }

    private F() {
    }

    public static F L() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", C2894l0.class, "zzi", L.class, "zzj", "zzk", C2864f0.class, "zzl"});
        }
        if (i11 == 3) {
            return new F();
        }
        C1414b c1414b = null;
        if (i11 == 4) {
            return new E(c1414b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final C2874h0 J() {
        C2874h0 c2874h0 = this.zze;
        return c2874h0 == null ? C2874h0.K() : c2874h0;
    }

    public final String M() {
        return this.zzf;
    }

    public final String N() {
        return this.zzg;
    }

    public final List O() {
        return this.zzk;
    }

    public final List P() {
        return this.zzi;
    }

    public final List Q() {
        return this.zzh;
    }

    public final List R() {
        return this.zzj;
    }
}
