package K1;

import N0.C0574a;
import java.util.Arrays;
import java.util.Collections;
import p023e1.O;

/* JADX INFO: compiled from: H263Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o implements InterfaceC0418m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f2438l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M f2439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.v f2440b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f2443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f2444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f2446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f2447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2448j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f2441c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f2442d = new a(128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2449k = -9223372036854775807L;

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f2450f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f2455e;

        public a(int i5) {
            this.f2455e = new byte[i5];
        }

        public void a(byte[] bArr, int i5, int i6) {
            if (this.f2451a) {
                int i7 = i6 - i5;
                byte[] bArr2 = this.f2455e;
                int length = bArr2.length;
                int i8 = this.f2453c;
                if (length < i8 + i7) {
                    this.f2455e = Arrays.copyOf(bArr2, (i8 + i7) * 2);
                }
                System.arraycopy(bArr, i5, this.f2455e, this.f2453c, i7);
                this.f2453c += i7;
            }
        }

        public boolean b(int i5, int i6) {
            int i7 = this.f2452b;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            if (i7 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i5 == 179 || i5 == 181) {
                                this.f2453c -= i6;
                                this.f2451a = false;
                                return true;
                            }
                        } else if ((i5 & 240) != 32) {
                            N0.m.h("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.f2454d = this.f2453c;
                            this.f2452b = 4;
                        }
                    } else if (i5 > 31) {
                        N0.m.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f2452b = 3;
                    }
                } else if (i5 != 181) {
                    N0.m.h("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f2452b = 2;
                }
            } else if (i5 == 176) {
                this.f2452b = 1;
                this.f2451a = true;
            }
            byte[] bArr = f2450f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f2451a = false;
            this.f2453c = 0;
            this.f2452b = 0;
        }
    }

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f2456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2460e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f2461f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f2462g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f2463h;

        public b(O o5) {
            this.f2456a = o5;
        }

        public void a(byte[] bArr, int i5, int i6) {
            if (this.f2458c) {
                int i7 = this.f2461f;
                int i8 = (i5 + 1) - i7;
                if (i8 >= i6) {
                    this.f2461f = i7 + (i6 - i5);
                } else {
                    this.f2459d = ((bArr[i8] & 192) >> 6) == 0;
                    this.f2458c = false;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void b(long j5, int i5, boolean z4) {
            C0574a.g(this.f2463h != -9223372036854775807L);
            if (this.f2460e == 182 && z4 && this.f2457b) {
                this.f2456a.b(this.f2463h, this.f2459d ? 1 : 0, (int) (j5 - this.f2462g), i5, null);
            }
            if (this.f2460e != 179) {
                this.f2462g = j5;
            }
        }

        public void c(int i5, long j5) {
            this.f2460e = i5;
            this.f2459d = false;
            this.f2457b = i5 == 182 || i5 == 179;
            this.f2458c = i5 == 182;
            this.f2461f = 0;
            this.f2463h = j5;
        }

        public void d() {
            this.f2457b = false;
            this.f2458c = false;
            this.f2459d = false;
            this.f2460e = -1;
        }
    }

    o(M m5) {
        this.f2439a = m5;
        if (m5 != null) {
            this.f2443e = new w(178, 128);
            this.f2440b = new N0.v();
        } else {
            this.f2443e = null;
            this.f2440b = null;
        }
    }

    private static K0.r a(a aVar, int i5, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f2455e, aVar.f2453c);
        N0.u uVar = new N0.u(bArrCopyOf);
        uVar.s(i5);
        uVar.s(4);
        uVar.q();
        uVar.r(8);
        if (uVar.g()) {
            uVar.r(4);
            uVar.r(3);
        }
        int iH = uVar.h(4);
        float f5 = 1.0f;
        if (iH == 15) {
            int iH2 = uVar.h(8);
            int iH3 = uVar.h(8);
            if (iH3 == 0) {
                N0.m.h("H263Reader", "Invalid aspect ratio");
            } else {
                f5 = iH2 / iH3;
            }
        } else {
            float[] fArr = f2438l;
            if (iH < fArr.length) {
                f5 = fArr[iH];
            } else {
                N0.m.h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (uVar.g()) {
            uVar.r(2);
            uVar.r(1);
            if (uVar.g()) {
                uVar.r(15);
                uVar.q();
                uVar.r(15);
                uVar.q();
                uVar.r(15);
                uVar.q();
                uVar.r(3);
                uVar.r(11);
                uVar.q();
                uVar.r(15);
                uVar.q();
            }
        }
        if (uVar.h(2) != 0) {
            N0.m.h("H263Reader", "Unhandled video object layer shape");
        }
        uVar.q();
        int iH4 = uVar.h(16);
        uVar.q();
        if (uVar.g()) {
            if (iH4 == 0) {
                N0.m.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i6 = 0;
                for (int i7 = iH4 - 1; i7 > 0; i7 >>= 1) {
                    i6++;
                }
                uVar.r(i6);
            }
        }
        uVar.q();
        int iH5 = uVar.h(13);
        uVar.q();
        int iH6 = uVar.h(13);
        uVar.q();
        uVar.q();
        return new K0.r.b().a0(str).o0("video/mp4v-es").t0(iH5).Y(iH6).k0(f5).b0(Collections.singletonList(bArrCopyOf)).K();
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        O0.d.a(this.f2441c);
        this.f2442d.c();
        b bVar = this.f2444f;
        if (bVar != null) {
            bVar.d();
        }
        w wVar = this.f2443e;
        if (wVar != null) {
            wVar.d();
        }
        this.f2445g = 0L;
        this.f2449k = -9223372036854775807L;
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        C0574a.i(this.f2444f);
        C0574a.i(this.f2447i);
        int iF = vVar.f();
        int iG = vVar.g();
        byte[] bArrE = vVar.e();
        this.f2445g += (long) vVar.a();
        this.f2447i.e(vVar, vVar.a());
        while (true) {
            int iC = O0.d.c(bArrE, iF, iG, this.f2441c);
            if (iC == iG) {
                break;
            }
            int i5 = iC + 3;
            int i6 = vVar.e()[i5] & 255;
            int i7 = iC - iF;
            int i8 = 0;
            if (!this.f2448j) {
                if (i7 > 0) {
                    this.f2442d.a(bArrE, iF, iC);
                }
                if (this.f2442d.b(i6, i7 < 0 ? -i7 : 0)) {
                    O o5 = this.f2447i;
                    a aVar = this.f2442d;
                    o5.a(a(aVar, aVar.f2454d, (String) C0574a.e(this.f2446h)));
                    this.f2448j = true;
                }
            }
            this.f2444f.a(bArrE, iF, iC);
            w wVar = this.f2443e;
            if (wVar != null) {
                if (i7 > 0) {
                    wVar.a(bArrE, iF, iC);
                } else {
                    i8 = -i7;
                }
                if (this.f2443e.b(i8)) {
                    w wVar2 = this.f2443e;
                    ((N0.v) N0.G.h(this.f2440b)).S(this.f2443e.f2613d, O0.d.r(wVar2.f2613d, wVar2.f2614e));
                    ((M) N0.G.h(this.f2439a)).a(this.f2449k, this.f2440b);
                }
                if (i6 == 178 && vVar.e()[iC + 2] == 1) {
                    this.f2443e.e(i6);
                }
            }
            int i9 = iG - iC;
            this.f2444f.b(this.f2445g - ((long) i9), i9, this.f2448j);
            this.f2444f.c(i6, this.f2449k);
            iF = i5;
        }
        if (!this.f2448j) {
            this.f2442d.a(bArrE, iF, iG);
        }
        this.f2444f.a(bArrE, iF, iG);
        w wVar3 = this.f2443e;
        if (wVar3 != null) {
            wVar3.a(bArrE, iF, iG);
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2446h = dVar.b();
        O oS = rVar.s(dVar.c(), 2);
        this.f2447i = oS;
        this.f2444f = new b(oS);
        M m5 = this.f2439a;
        if (m5 != null) {
            m5.b(rVar, dVar);
        }
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
        C0574a.i(this.f2444f);
        if (z4) {
            this.f2444f.b(this.f2445g, 0, this.f2448j);
            this.f2444f.d();
        }
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2449k = j5;
    }
}
