package P6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1105l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1101k1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1106l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class s extends AbstractC1071e1 implements J1 {
    private static final s zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private D0 zzf;
    private String zzg;
    private C0739f zzh;
    private int zzi;
    private F zzj;
    private L zzk;
    private C1105l0 zzl;
    private C0743j zzm;
    private q zzn;
    private C0746m zzo;
    private P zzp;
    private D zzq;
    private H zzr;
    private z zzs;
    private InterfaceC1106l1 zzt;
    private InterfaceC1101k1 zzu;
    private String zzv;
    private InterfaceC1106l1 zzw;
    private boolean zzx;
    private double zzy;
    private D0 zzz;

    static {
        s sVar = new s();
        zzb = sVar;
        AbstractC1071e1.C(s.class, sVar);
    }

    private s() {
        D0 d0 = D0.b;
        this.zzf = d0;
        this.zzg = "";
        this.zzt = AbstractC1071e1.w();
        this.zzu = AbstractC1071e1.v();
        this.zzv = "";
        this.zzw = AbstractC1071e1.w();
        this.zzx = true;
        this.zzz = d0;
    }

    static /* synthetic */ void Y(s sVar, int i, C0741h c0741h) {
        c0741h.getClass();
        InterfaceC1106l1 interfaceC1106l1 = sVar.zzt;
        if (!interfaceC1106l1.c()) {
            sVar.zzt = AbstractC1071e1.x(interfaceC1106l1);
        }
        sVar.zzt.set(i, c0741h);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", t.a, "zzf", "zzg", "zzi", v.a, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", C0741h.class, "zzv", "zzw", C0741h.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i2 == 3) {
            return new s();
        }
        C0735b c0735b = null;
        if (i2 == 4) {
            return new r(c0735b);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzA = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int J() {
        int iA = w.a(this.zzi);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int K() {
        return this.zzt.size();
    }

    public final C1105l0 L() {
        C1105l0 c1105l0 = this.zzl;
        return c1105l0 == null ? C1105l0.K() : c1105l0;
    }

    public final D N() {
        D d = this.zzq;
        return d == null ? D.M() : d;
    }

    public final F O() {
        F f = this.zzj;
        return f == null ? F.L() : f;
    }

    public final H P() {
        H h = this.zzr;
        return h == null ? H.K() : h;
    }

    public final L Q() {
        L l = this.zzk;
        return l == null ? L.K() : l;
    }

    public final P R() {
        P p = this.zzp;
        return p == null ? P.M() : p;
    }

    public final C0743j S() {
        C0743j c0743j = this.zzm;
        return c0743j == null ? C0743j.K() : c0743j;
    }

    public final C0746m T() {
        C0746m c0746m = this.zzo;
        return c0746m == null ? C0746m.K() : c0746m;
    }

    public final q U() {
        q qVar = this.zzn;
        return qVar == null ? q.K() : qVar;
    }

    public final D0 V() {
        return this.zzf;
    }

    public final String W() {
        return this.zzg;
    }

    public final List X() {
        return this.zzt;
    }

    public final boolean Z() {
        return (this.zzd & 4096) != 0;
    }

    public final boolean a0() {
        return (this.zzd & 32) != 0;
    }

    public final boolean b0() {
        return (this.zzd & 8192) != 0;
    }

    public final boolean c0() {
        return (this.zzd & 64) != 0;
    }

    public final boolean d0() {
        return (this.zzd & 2048) != 0;
    }

    public final boolean e0() {
        return (this.zzd & 128) != 0;
    }

    public final boolean f0() {
        return (this.zzd & 256) != 0;
    }

    public final boolean g0() {
        return (this.zzd & 1024) != 0;
    }

    public final boolean h0() {
        return (this.zzd & 512) != 0;
    }

    public final int i0() {
        int iA = u.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
