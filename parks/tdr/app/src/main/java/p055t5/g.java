package p055t5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1096j1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class g extends AbstractC1071e1 implements J1 {
    private static final g zzb;
    private int zzd;
    private InterfaceC1096j1 zze = AbstractC1071e1.t();
    private InterfaceC1096j1 zzf = AbstractC1071e1.t();
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        g gVar = new g();
        zzb = gVar;
        AbstractC1071e1.C(g.class, gVar);
    }

    private g() {
    }

    public static f J() {
        return (f) zzb.m();
    }

    static /* synthetic */ void L(g gVar, int i) {
        gVar.zzd |= 2;
        gVar.zzh = i;
    }

    static /* synthetic */ void M(g gVar, float f) {
        InterfaceC1096j1 interfaceC1096j1 = gVar.zze;
        if (!interfaceC1096j1.c()) {
            gVar.zze = AbstractC1071e1.u(interfaceC1096j1);
        }
        gVar.zze.A(f);
    }

    static /* synthetic */ void N(g gVar, float f) {
        InterfaceC1096j1 interfaceC1096j1 = gVar.zzf;
        if (!interfaceC1096j1.c()) {
            gVar.zzf = AbstractC1071e1.u(interfaceC1096j1);
        }
        gVar.zzf.A(f);
    }

    static /* synthetic */ void O(g gVar, int i) {
        gVar.zzd |= 1;
        gVar.zzg = i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new g();
        }
        C1903b c1903b = null;
        if (i2 == 4) {
            return new f(c1903b);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
