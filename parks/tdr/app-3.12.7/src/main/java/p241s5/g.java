package p241s5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2885j1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class g extends AbstractC2860e1 implements J1 {
    private static final g zzb;
    private int zzd;
    private InterfaceC2885j1 zze = AbstractC2860e1.t();
    private InterfaceC2885j1 zzf = AbstractC2860e1.t();
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        g gVar = new g();
        zzb = gVar;
        AbstractC2860e1.C(g.class, gVar);
    }

    private g() {
    }

    public static f J() {
        return (f) zzb.m();
    }

    static /* synthetic */ void L(g gVar, int i10) {
        gVar.zzd |= 2;
        gVar.zzh = i10;
    }

    static /* synthetic */ void M(g gVar, float f10) {
        InterfaceC2885j1 interfaceC2885j1 = gVar.zze;
        if (!interfaceC2885j1.c()) {
            gVar.zze = AbstractC2860e1.u(interfaceC2885j1);
        }
        gVar.zze.z(f10);
    }

    static /* synthetic */ void N(g gVar, float f10) {
        InterfaceC2885j1 interfaceC2885j1 = gVar.zzf;
        if (!interfaceC2885j1.c()) {
            gVar.zzf = AbstractC2860e1.u(interfaceC2885j1);
        }
        gVar.zzf.z(f10);
    }

    static /* synthetic */ void O(g gVar, int i10) {
        gVar.zzd |= 1;
        gVar.zzg = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new g();
        }
        C4871b c4871b = null;
        if (i11 == 4) {
            return new f(c4871b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
