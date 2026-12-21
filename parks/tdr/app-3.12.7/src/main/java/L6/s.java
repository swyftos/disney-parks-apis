package L6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2894l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2890k1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class s extends AbstractC2860e1 implements J1 {
    private static final s zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private D0 zzf;
    private String zzg;
    private C1418f zzh;
    private int zzi;
    private F zzj;
    private L zzk;
    private C2894l0 zzl;
    private C1422j zzm;
    private q zzn;
    private C1425m zzo;
    private P zzp;
    private D zzq;
    private H zzr;
    private z zzs;
    private InterfaceC2895l1 zzt;
    private InterfaceC2890k1 zzu;
    private String zzv;
    private InterfaceC2895l1 zzw;
    private boolean zzx;
    private double zzy;
    private D0 zzz;

    static {
        s sVar = new s();
        zzb = sVar;
        AbstractC2860e1.C(s.class, sVar);
    }

    private s() {
        D0 d10 = D0.f27767b;
        this.zzf = d10;
        this.zzg = "";
        this.zzt = AbstractC2860e1.w();
        this.zzu = AbstractC2860e1.v();
        this.zzv = "";
        this.zzw = AbstractC2860e1.w();
        this.zzx = true;
        this.zzz = d10;
    }

    static /* synthetic */ void Y(s sVar, int i10, C1420h c1420h) {
        c1420h.getClass();
        InterfaceC2895l1 interfaceC2895l1 = sVar.zzt;
        if (!interfaceC2895l1.c()) {
            sVar.zzt = AbstractC2860e1.x(interfaceC2895l1);
        }
        sVar.zzt.set(i10, c1420h);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", t.f6605a, "zzf", "zzg", "zzi", v.f6606a, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", C1420h.class, "zzv", "zzw", C1420h.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i11 == 3) {
            return new s();
        }
        C1414b c1414b = null;
        if (i11 == 4) {
            return new r(c1414b);
        }
        if (i11 == 5) {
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

    public final C2894l0 L() {
        C2894l0 c2894l0 = this.zzl;
        return c2894l0 == null ? C2894l0.K() : c2894l0;
    }

    public final D N() {
        D d10 = this.zzq;
        return d10 == null ? D.M() : d10;
    }

    public final F O() {
        F f10 = this.zzj;
        return f10 == null ? F.L() : f10;
    }

    public final H P() {
        H h10 = this.zzr;
        return h10 == null ? H.K() : h10;
    }

    public final L Q() {
        L l10 = this.zzk;
        return l10 == null ? L.K() : l10;
    }

    public final P R() {
        P p10 = this.zzp;
        return p10 == null ? P.M() : p10;
    }

    public final C1422j S() {
        C1422j c1422j = this.zzm;
        return c1422j == null ? C1422j.K() : c1422j;
    }

    public final C1425m T() {
        C1425m c1425m = this.zzo;
        return c1425m == null ? C1425m.K() : c1425m;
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
