package p055t5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class m extends AbstractC1071e1 implements J1 {
    private static final m zzb;
    private int zzd;
    private j zzj;
    private H2 zzl;
    private String zze = "";
    private D0 zzf = D0.b;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private int zzk = 1;
    private int zzm = 320;
    private int zzn = 4;
    private int zzo = 2;

    static {
        m mVar = new m();
        zzb = mVar;
        AbstractC1071e1.C(m.class, mVar);
    }

    private m() {
    }

    public static l J() {
        return (l) zzb.m();
    }

    static /* synthetic */ void L(m mVar, j jVar) {
        jVar.getClass();
        mVar.zzj = jVar;
        mVar.zzd |= 32;
    }

    static /* synthetic */ void M(m mVar, D0 d0) {
        d0.getClass();
        mVar.zzd |= 2;
        mVar.zzf = d0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i2 == 3) {
            return new m();
        }
        k kVar = null;
        if (i2 == 4) {
            return new l(kVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
