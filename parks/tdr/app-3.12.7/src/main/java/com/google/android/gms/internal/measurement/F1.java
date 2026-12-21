package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F1 extends J3 implements InterfaceC2760o4 {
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
        F1 f10 = new F1();
        zze = f10;
        J3.r(F1.class, f10);
    }

    private F1() {
    }

    static /* synthetic */ void B0(F1 f10, String str) {
        str.getClass();
        f10.zzg |= 8192;
        f10.zzae = str;
    }

    static /* synthetic */ void C0(F1 f10) {
        f10.zzg &= -8193;
        f10.zzae = zze.zzae;
    }

    static /* synthetic */ void D0(F1 f10, Iterable iterable) {
        P3 p10 = f10.zzaf;
        if (!p10.c()) {
            f10.zzaf = J3.o(p10);
        }
        S2.c(iterable, f10.zzaf);
    }

    static /* synthetic */ void F0(F1 f10, String str) {
        str.getClass();
        f10.zzg |= 16384;
        f10.zzag = str;
    }

    static /* synthetic */ void G0(F1 f10, int i10) {
        f10.c1();
        f10.zzi.remove(i10);
    }

    static /* synthetic */ void H0(F1 f10, int i10, O1 o10) {
        o10.getClass();
        f10.d1();
        f10.zzj.set(i10, o10);
    }

    static /* synthetic */ void I0(F1 f10, O1 o10) {
        o10.getClass();
        f10.d1();
        f10.zzj.add(o10);
    }

    static /* synthetic */ void J0(F1 f10, Iterable iterable) {
        f10.d1();
        S2.c(iterable, f10.zzj);
    }

    static /* synthetic */ void K0(F1 f10, int i10) {
        f10.d1();
        f10.zzj.remove(i10);
    }

    static /* synthetic */ void L0(F1 f10, long j10) {
        f10.zzf |= 2;
        f10.zzk = j10;
    }

    public static E1 L1() {
        return (E1) zze.s();
    }

    static /* synthetic */ void M(F1 f10) {
        f10.zzf &= Integer.MAX_VALUE;
        f10.zzP = zze.zzP;
    }

    static /* synthetic */ void M0(F1 f10, long j10) {
        f10.zzf |= 4;
        f10.zzl = j10;
    }

    static /* synthetic */ void N(F1 f10, int i10) {
        f10.zzg |= 2;
        f10.zzR = i10;
    }

    static /* synthetic */ void N0(F1 f10, long j10) {
        f10.zzf |= 8;
        f10.zzm = j10;
    }

    static /* synthetic */ void O(F1 f10, int i10, C2798u1 c2798u1) {
        c2798u1.getClass();
        f10.c1();
        f10.zzi.set(i10, c2798u1);
    }

    static /* synthetic */ void O0(F1 f10, long j10) {
        f10.zzf |= 16;
        f10.zzn = j10;
    }

    static /* synthetic */ void P(F1 f10, String str) {
        str.getClass();
        f10.zzg |= 4;
        f10.zzS = str;
    }

    static /* synthetic */ void P0(F1 f10) {
        f10.zzf &= -17;
        f10.zzn = 0L;
    }

    static /* synthetic */ void Q(F1 f10, I1 i10) {
        i10.getClass();
        f10.zzT = i10;
        f10.zzg |= 8;
    }

    static /* synthetic */ void Q0(F1 f10, long j10) {
        f10.zzf |= 32;
        f10.zzo = j10;
    }

    static /* synthetic */ void R0(F1 f10) {
        f10.zzf &= -33;
        f10.zzo = 0L;
    }

    static /* synthetic */ void S0(F1 f10, String str) {
        f10.zzf |= 64;
        f10.zzp = "android";
    }

    static /* synthetic */ void T0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 128;
        f10.zzq = str;
    }

    static /* synthetic */ void U(F1 f10, Iterable iterable) {
        N3 n10 = f10.zzU;
        if (!n10.c()) {
            int size = n10.size();
            f10.zzU = n10.f(size == 0 ? 10 : size + size);
        }
        S2.c(iterable, f10.zzU);
    }

    static /* synthetic */ void U0(F1 f10) {
        f10.zzf &= -129;
        f10.zzq = zze.zzq;
    }

    static /* synthetic */ void V(F1 f10, C2798u1 c2798u1) {
        c2798u1.getClass();
        f10.c1();
        f10.zzi.add(c2798u1);
    }

    static /* synthetic */ void V0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 256;
        f10.zzr = str;
    }

    static /* synthetic */ void W(F1 f10, long j10) {
        f10.zzg |= 16;
        f10.zzV = j10;
    }

    static /* synthetic */ void W0(F1 f10) {
        f10.zzf &= -257;
        f10.zzr = zze.zzr;
    }

    static /* synthetic */ void X(F1 f10, long j10) {
        f10.zzg |= 32;
        f10.zzW = j10;
    }

    static /* synthetic */ void X0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 512;
        f10.zzs = str;
    }

    static /* synthetic */ void Y(F1 f10, String str) {
        f10.zzg |= 128;
        f10.zzY = str;
    }

    static /* synthetic */ void Y0(F1 f10, int i10) {
        f10.zzf |= 1024;
        f10.zzt = i10;
    }

    static /* synthetic */ void Z(F1 f10, Iterable iterable) {
        f10.c1();
        S2.c(iterable, f10.zzi);
    }

    static /* synthetic */ void Z0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 2048;
        f10.zzu = str;
    }

    static /* synthetic */ void a1(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 4096;
        f10.zzv = str;
    }

    static /* synthetic */ void b0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 8192;
        f10.zzw = str;
    }

    static /* synthetic */ void c0(F1 f10, long j10) {
        f10.zzf |= 16384;
        f10.zzx = j10;
    }

    private final void c1() {
        P3 p10 = this.zzi;
        if (p10.c()) {
            return;
        }
        this.zzi = J3.o(p10);
    }

    static /* synthetic */ void d0(F1 f10, long j10) {
        f10.zzf |= 32768;
        f10.zzy = 68000L;
    }

    private final void d1() {
        P3 p10 = this.zzj;
        if (p10.c()) {
            return;
        }
        this.zzj = J3.o(p10);
    }

    static /* synthetic */ void e0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 65536;
        f10.zzz = str;
    }

    static /* synthetic */ void f0(F1 f10) {
        f10.zzf &= -65537;
        f10.zzz = zze.zzz;
    }

    static /* synthetic */ void g0(F1 f10, boolean z10) {
        f10.zzf |= 131072;
        f10.zzA = z10;
    }

    static /* synthetic */ void h0(F1 f10) {
        f10.zzf &= -131073;
        f10.zzA = false;
    }

    static /* synthetic */ void i0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 262144;
        f10.zzB = str;
    }

    static /* synthetic */ void j0(F1 f10) {
        f10.zzf &= -262145;
        f10.zzB = zze.zzB;
    }

    static /* synthetic */ void k0(F1 f10, long j10) {
        f10.zzf |= 524288;
        f10.zzC = j10;
    }

    static /* synthetic */ void l0(F1 f10, int i10) {
        f10.zzf |= 1048576;
        f10.zzD = i10;
    }

    static /* synthetic */ void m0(F1 f10, String str) {
        f10.zzf |= 2097152;
        f10.zzE = str;
    }

    static /* synthetic */ void n0(F1 f10) {
        f10.zzf &= -2097153;
        f10.zzE = zze.zzE;
    }

    static /* synthetic */ void o0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 4194304;
        f10.zzF = str;
    }

    static /* synthetic */ void p0(F1 f10, boolean z10) {
        f10.zzf |= 8388608;
        f10.zzG = z10;
    }

    static /* synthetic */ void q0(F1 f10, Iterable iterable) {
        P3 p10 = f10.zzH;
        if (!p10.c()) {
            f10.zzH = J3.o(p10);
        }
        S2.c(iterable, f10.zzH);
    }

    static /* synthetic */ void s0(F1 f10, String str) {
        str.getClass();
        f10.zzf |= 16777216;
        f10.zzI = str;
    }

    static /* synthetic */ void t0(F1 f10, int i10) {
        f10.zzf |= 33554432;
        f10.zzJ = i10;
    }

    static /* synthetic */ void u0(F1 f10, int i10) {
        f10.zzf |= 1;
        f10.zzh = 1;
    }

    static /* synthetic */ void v0(F1 f10) {
        f10.zzf &= -268435457;
        f10.zzM = zze.zzM;
    }

    static /* synthetic */ void w0(F1 f10, long j10) {
        f10.zzf |= 536870912;
        f10.zzN = j10;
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

    public final C2798u1 K1(int i10) {
        return (C2798u1) this.zzi.get(i10);
    }

    public final List L() {
        return this.zzj;
    }

    public final O1 N1(int i10) {
        return (O1) this.zzj.get(i10);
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
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zze, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zzf", "zzg", "zzh", "zzi", C2798u1.class, "zzj", O1.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", C2771q1.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", C2743m1.f27527a, "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
        }
        if (i11 == 3) {
            return new F1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new E1(c2735l1);
        }
        if (i11 != 5) {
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
