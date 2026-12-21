package L6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import java.util.List;

/* JADX INFO: renamed from: L6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1413a extends AbstractC2860e1<C1413a, x> implements J1 {
    private static final C1413a zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private InterfaceC2895l1 zze = AbstractC2860e1.w();
    private String zzg = "";
    private D0 zzh = D0.f27767b;

    static {
        C1413a c1413a = new C1413a();
        zzb = c1413a;
        AbstractC2860e1.C(C1413a.class, c1413a);
    }

    private C1413a() {
    }

    public static C1413a K(byte[] bArr, P0 p10) throws zzer {
        return (C1413a) AbstractC2860e1.s(zzb, bArr, p10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", s.class, "zzf", C1423k.f6603a, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C1413a();
        }
        C1414b c1414b = null;
        if (i11 == 4) {
            return new x(c1414b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List L() {
        return this.zze;
    }
}
