package P6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1075f0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1085h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1105l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1106l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F extends AbstractC1071e1 implements J1 {
    private static final F zzb;
    private int zzd;
    private C1085h0 zze;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";
    private InterfaceC1106l1 zzh = AbstractC1071e1.w();
    private InterfaceC1106l1 zzi = AbstractC1071e1.w();
    private InterfaceC1106l1 zzj = AbstractC1071e1.w();
    private InterfaceC1106l1 zzk = AbstractC1071e1.w();
    private String zzl = "";

    static {
        F f = new F();
        zzb = f;
        AbstractC1071e1.C(F.class, f);
    }

    private F() {
    }

    public static F L() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", C1105l0.class, "zzi", L.class, "zzj", "zzk", C1075f0.class, "zzl"});
        }
        if (i2 == 3) {
            return new F();
        }
        C0735b c0735b = null;
        if (i2 == 4) {
            return new E(c0735b);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final C1085h0 J() {
        C1085h0 c1085h0 = this.zze;
        return c1085h0 == null ? C1085h0.K() : c1085h0;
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
