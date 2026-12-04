package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F1 extends J3 implements InterfaceC0971o4 {
    public static final /* synthetic */ int zza = 0;
    private static final F1 zze;
    private boolean zzA;
    private long zzC;
    private int zzD;
    private boolean zzG;
    private int zzJ;
    private int zzK;
    private int zzL;
    private long zzN;
    private long zzO;
    private int zzR;
    private I1 zzT;
    private long zzV;
    private long zzW;
    private int zzZ;
    private boolean zzaa;
    private boolean zzac;
    private A1 zzad;
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzt;
    private long zzx;
    private long zzy;
    private P3 zzi = J3.n();
    private P3 zzj = J3.n();
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzs = "";
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";
    private String zzz = "";
    private String zzB = "";
    private String zzE = "";
    private String zzF = "";
    private P3 zzH = J3.n();
    private String zzI = "";
    private String zzM = "";
    private String zzP = "";
    private String zzQ = "";
    private String zzS = "";
    private N3 zzU = J3.k();
    private String zzX = "";
    private String zzY = "";
    private String zzab = "";
    private String zzae = "";
    private P3 zzaf = J3.n();
    private String zzag = "";

    static {
        F1 f1 = new F1();
        zze = f1;
        J3.r(F1.class, f1);
    }

    private F1() {
    }

    static /* synthetic */ void B0(F1 f1, String str) {
        str.getClass();
        f1.zzg |= 8192;
        f1.zzae = str;
    }

    static /* synthetic */ void C0(F1 f1) {
        f1.zzg &= -8193;
        f1.zzae = zze.zzae;
    }

    static /* synthetic */ void D0(F1 f1, Iterable iterable) {
        P3 p3 = f1.zzaf;
        if (!p3.c()) {
            f1.zzaf = J3.o(p3);
        }
        S2.c(iterable, f1.zzaf);
    }

    static /* synthetic */ void F0(F1 f1, String str) {
        str.getClass();
        f1.zzg |= 16384;
        f1.zzag = str;
    }

    static /* synthetic */ void G0(F1 f1, int i) {
        f1.c1();
        f1.zzi.remove(i);
    }

    static /* synthetic */ void H0(F1 f1, int i, O1 o1) {
        o1.getClass();
        f1.d1();
        f1.zzj.set(i, o1);
    }

    static /* synthetic */ void I0(F1 f1, O1 o1) {
        o1.getClass();
        f1.d1();
        f1.zzj.add(o1);
    }

    static /* synthetic */ void J0(F1 f1, Iterable iterable) {
        f1.d1();
        S2.c(iterable, f1.zzj);
    }

    static /* synthetic */ void K0(F1 f1, int i) {
        f1.d1();
        f1.zzj.remove(i);
    }

    static /* synthetic */ void L(F1 f1) {
        f1.zzf &= Integer.MAX_VALUE;
        f1.zzP = zze.zzP;
    }

    static /* synthetic */ void L0(F1 f1, long j) {
        f1.zzf |= 2;
        f1.zzk = j;
    }

    public static E1 L1() {
        return (E1) zze.s();
    }

    static /* synthetic */ void M(F1 f1, int i) {
        f1.zzg |= 2;
        f1.zzR = i;
    }

    static /* synthetic */ void M0(F1 f1, long j) {
        f1.zzf |= 4;
        f1.zzl = j;
    }

    static /* synthetic */ void N(F1 f1, int i, C1009u1 c1009u1) {
        c1009u1.getClass();
        f1.c1();
        f1.zzi.set(i, c1009u1);
    }

    static /* synthetic */ void N0(F1 f1, long j) {
        f1.zzf |= 8;
        f1.zzm = j;
    }

    static /* synthetic */ void O(F1 f1, String str) {
        str.getClass();
        f1.zzg |= 4;
        f1.zzS = str;
    }

    static /* synthetic */ void O0(F1 f1, long j) {
        f1.zzf |= 16;
        f1.zzn = j;
    }

    static /* synthetic */ void P0(F1 f1) {
        f1.zzf &= -17;
        f1.zzn = 0L;
    }

    static /* synthetic */ void Q0(F1 f1, long j) {
        f1.zzf |= 32;
        f1.zzo = j;
    }

    static /* synthetic */ void R0(F1 f1) {
        f1.zzf &= -33;
        f1.zzo = 0L;
    }

    static /* synthetic */ void S(F1 f1, I1 i1) {
        i1.getClass();
        f1.zzT = i1;
        f1.zzg |= 8;
    }

    static /* synthetic */ void S0(F1 f1, String str) {
        f1.zzf |= 64;
        f1.zzp = "android";
    }

    static /* synthetic */ void T0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 128;
        f1.zzq = str;
    }

    static /* synthetic */ void U(F1 f1, Iterable iterable) {
        N3 n3 = f1.zzU;
        if (!n3.c()) {
            int size = n3.size();
            f1.zzU = n3.f(size == 0 ? 10 : size + size);
        }
        S2.c(iterable, f1.zzU);
    }

    static /* synthetic */ void U0(F1 f1) {
        f1.zzf &= -129;
        f1.zzq = zze.zzq;
    }

    static /* synthetic */ void V(F1 f1, C1009u1 c1009u1) {
        c1009u1.getClass();
        f1.c1();
        f1.zzi.add(c1009u1);
    }

    static /* synthetic */ void V0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 256;
        f1.zzr = str;
    }

    static /* synthetic */ void W(F1 f1, long j) {
        f1.zzg |= 16;
        f1.zzV = j;
    }

    static /* synthetic */ void W0(F1 f1) {
        f1.zzf &= -257;
        f1.zzr = zze.zzr;
    }

    static /* synthetic */ void X(F1 f1, long j) {
        f1.zzg |= 32;
        f1.zzW = j;
    }

    static /* synthetic */ void X0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 512;
        f1.zzs = str;
    }

    static /* synthetic */ void Y(F1 f1, String str) {
        f1.zzg |= 128;
        f1.zzY = str;
    }

    static /* synthetic */ void Y0(F1 f1, int i) {
        f1.zzf |= 1024;
        f1.zzt = i;
    }

    static /* synthetic */ void Z(F1 f1, Iterable iterable) {
        f1.c1();
        S2.c(iterable, f1.zzi);
    }

    static /* synthetic */ void Z0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 2048;
        f1.zzu = str;
    }

    static /* synthetic */ void a1(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 4096;
        f1.zzv = str;
    }

    static /* synthetic */ void b0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 8192;
        f1.zzw = str;
    }

    static /* synthetic */ void c0(F1 f1, long j) {
        f1.zzf |= 16384;
        f1.zzx = j;
    }

    private final void c1() {
        P3 p3 = this.zzi;
        if (p3.c()) {
            return;
        }
        this.zzi = J3.o(p3);
    }

    static /* synthetic */ void d0(F1 f1, long j) {
        f1.zzf |= 32768;
        f1.zzy = 68000L;
    }

    private final void d1() {
        P3 p3 = this.zzj;
        if (p3.c()) {
            return;
        }
        this.zzj = J3.o(p3);
    }

    static /* synthetic */ void e0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 65536;
        f1.zzz = str;
    }

    static /* synthetic */ void f0(F1 f1) {
        f1.zzf &= -65537;
        f1.zzz = zze.zzz;
    }

    static /* synthetic */ void g0(F1 f1, boolean z) {
        f1.zzf |= 131072;
        f1.zzA = z;
    }

    static /* synthetic */ void h0(F1 f1) {
        f1.zzf &= -131073;
        f1.zzA = false;
    }

    static /* synthetic */ void i0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 262144;
        f1.zzB = str;
    }

    static /* synthetic */ void j0(F1 f1) {
        f1.zzf &= -262145;
        f1.zzB = zze.zzB;
    }

    static /* synthetic */ void k0(F1 f1, long j) {
        f1.zzf |= 524288;
        f1.zzC = j;
    }

    static /* synthetic */ void l0(F1 f1, int i) {
        f1.zzf |= 1048576;
        f1.zzD = i;
    }

    static /* synthetic */ void m0(F1 f1, String str) {
        f1.zzf |= 2097152;
        f1.zzE = str;
    }

    static /* synthetic */ void n0(F1 f1) {
        f1.zzf &= -2097153;
        f1.zzE = zze.zzE;
    }

    static /* synthetic */ void o0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 4194304;
        f1.zzF = str;
    }

    static /* synthetic */ void p0(F1 f1, boolean z) {
        f1.zzf |= 8388608;
        f1.zzG = z;
    }

    static /* synthetic */ void q0(F1 f1, Iterable iterable) {
        P3 p3 = f1.zzH;
        if (!p3.c()) {
            f1.zzH = J3.o(p3);
        }
        S2.c(iterable, f1.zzH);
    }

    static /* synthetic */ void s0(F1 f1, String str) {
        str.getClass();
        f1.zzf |= 16777216;
        f1.zzI = str;
    }

    static /* synthetic */ void t0(F1 f1, int i) {
        f1.zzf |= 33554432;
        f1.zzJ = i;
    }

    static /* synthetic */ void u0(F1 f1, int i) {
        f1.zzf |= 1;
        f1.zzh = 1;
    }

    static /* synthetic */ void v0(F1 f1) {
        f1.zzf &= -268435457;
        f1.zzM = zze.zzM;
    }

    static /* synthetic */ void w0(F1 f1, long j) {
        f1.zzf |= 536870912;
        f1.zzN = j;
    }

    public final String A() {
        return this.zzI;
    }

    public final boolean A0() {
        return (this.zzf & 1048576) != 0;
    }

    public final long A1() {
        return this.zzN;
    }

    public final String B() {
        return this.zzF;
    }

    public final long B1() {
        return this.zzC;
    }

    public final String C() {
        return this.zzE;
    }

    public final long C1() {
        return this.zzV;
    }

    public final String D() {
        return this.zzq;
    }

    public final long D1() {
        return this.zzm;
    }

    public final String E() {
        return this.zzp;
    }

    public final long E1() {
        return this.zzx;
    }

    public final String F() {
        return this.zzz;
    }

    public final long F1() {
        return this.zzo;
    }

    public final String G() {
        return this.zzae;
    }

    public final long G1() {
        return this.zzn;
    }

    public final String H() {
        return this.zzs;
    }

    public final long H1() {
        return this.zzl;
    }

    public final List I() {
        return this.zzH;
    }

    public final long I1() {
        return this.zzk;
    }

    public final List J() {
        return this.zzi;
    }

    public final long J1() {
        return this.zzy;
    }

    public final List K() {
        return this.zzj;
    }

    public final C1009u1 K1(int i) {
        return (C1009u1) this.zzi.get(i);
    }

    public final O1 N1(int i) {
        return (O1) this.zzj.get(i);
    }

    public final String O1() {
        return this.zzS;
    }

    public final String P1() {
        return this.zzv;
    }

    public final String Q1() {
        return this.zzB;
    }

    public final String R1() {
        return this.zzu;
    }

    public final int a0() {
        return this.zzJ;
    }

    public final int b1() {
        return this.zzD;
    }

    public final boolean e1() {
        return (this.zzf & 536870912) != 0;
    }

    public final boolean f1() {
        return (this.zzg & 128) != 0;
    }

    public final boolean g1() {
        return (this.zzf & 524288) != 0;
    }

    public final boolean h1() {
        return (this.zzg & 16) != 0;
    }

    public final boolean i1() {
        return (this.zzf & 8) != 0;
    }

    public final boolean j1() {
        return (this.zzf & 16384) != 0;
    }

    public final boolean k1() {
        return (this.zzf & 131072) != 0;
    }

    public final boolean l1() {
        return (this.zzf & 32) != 0;
    }

    public final boolean m1() {
        return (this.zzf & 16) != 0;
    }

    public final boolean n1() {
        return (this.zzf & 1) != 0;
    }

    public final boolean o1() {
        return (this.zzg & 2) != 0;
    }

    public final boolean p1() {
        return (this.zzf & 8388608) != 0;
    }

    public final boolean q1() {
        return (this.zzg & 8192) != 0;
    }

    public final boolean r1() {
        return (this.zzf & 4) != 0;
    }

    public final boolean s1() {
        return (this.zzf & 1024) != 0;
    }

    public final boolean t1() {
        return (this.zzf & 2) != 0;
    }

    public final boolean u1() {
        return (this.zzf & 32768) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zze, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zzf", "zzg", "zzh", "zzi", C1009u1.class, "zzj", O1.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", C0982q1.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", C0954m1.a, "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
        }
        if (i2 == 3) {
            return new F1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new E1(c0946l1);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final int v1() {
        return this.zzi.size();
    }

    public final String w() {
        return this.zzw;
    }

    public final int w1() {
        return this.zzh;
    }

    public final String x() {
        return this.zzY;
    }

    public final boolean x0() {
        return this.zzA;
    }

    public final int x1() {
        return this.zzR;
    }

    public final String y() {
        return this.zzr;
    }

    public final boolean y0() {
        return this.zzG;
    }

    public final int y1() {
        return this.zzt;
    }

    public final String z() {
        return this.zzP;
    }

    public final boolean z0() {
        return (this.zzf & 33554432) != 0;
    }

    public final int z1() {
        return this.zzj.size();
    }
}
