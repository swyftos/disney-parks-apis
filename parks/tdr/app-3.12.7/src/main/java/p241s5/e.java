package p241s5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e extends AbstractC2860e1 implements J1 {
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
        AbstractC2860e1.C(e.class, eVar);
    }

    private e() {
        D0 d10 = D0.f27767b;
        this.zzf = d10;
        this.zzg = "";
        this.zzh = d10;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static C4873d J() {
        return (C4873d) zzb.m();
    }

    static /* synthetic */ void L(e eVar, D0 d10) {
        d10.getClass();
        eVar.zzd |= 2;
        eVar.zzf = d10;
    }

    static /* synthetic */ void M(e eVar, D0 d10) {
        d10.getClass();
        eVar.zzd |= 8;
        eVar.zzh = d10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new e();
        }
        C4872c c4872c = null;
        if (i11 == 4) {
            return new C4873d(c4872c);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
