package P6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1106l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import java.util.List;

/* JADX INFO: renamed from: P6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0734a extends AbstractC1071e1<C0734a, x> implements J1 {
    private static final C0734a zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private InterfaceC1106l1 zze = AbstractC1071e1.w();
    private String zzg = "";
    private D0 zzh = D0.b;

    static {
        C0734a c0734a = new C0734a();
        zzb = c0734a;
        AbstractC1071e1.C(C0734a.class, c0734a);
    }

    private C0734a() {
    }

    public static C0734a K(byte[] bArr, P0 p0) throws zzer {
        return (C0734a) AbstractC1071e1.s(zzb, bArr, p0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", s.class, "zzf", C0744k.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new C0734a();
        }
        C0735b c0735b = null;
        if (i2 == 4) {
            return new x(c0735b);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List L() {
        return this.zze;
    }
}
