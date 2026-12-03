package p055t5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class e extends AbstractC1071e1 implements J1 {
    private static final e zzb;
    private int zzd;
    private String zze = "";
    private D0 zzf;
    private String zzg;
    private D0 zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    static {
        e eVar = new e();
        zzb = eVar;
        AbstractC1071e1.C(e.class, eVar);
    }

    private e() {
        D0 d0 = D0.b;
        this.zzf = d0;
        this.zzg = "";
        this.zzh = d0;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static C1905d J() {
        return (C1905d) zzb.m();
    }

    static /* synthetic */ void L(e eVar, D0 d0) {
        d0.getClass();
        eVar.zzd |= 2;
        eVar.zzf = d0;
    }

    static /* synthetic */ void M(e eVar, D0 d0) {
        d0.getClass();
        eVar.zzd |= 8;
        eVar.zzh = d0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new e();
        }
        C1904c c1904c = null;
        if (i2 == 4) {
            return new C1905d(c1904c);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
