package J1;

import M0.C1466a;
import java.util.Arrays;
import java.util.Collections;
import p042d1.O;

/* JADX INFO: compiled from: H263Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o implements InterfaceC0906m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f3993l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M f3994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.v f3995b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f3998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f3999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f4000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f4001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f4002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4003j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f3996c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3997d = new a(128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f4004k = -9223372036854775807L;

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f4005f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4009d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f4010e;

        public a(int i10) {
            this.f4010e = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f4006a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f4010e;
                int length = bArr2.length;
                int i13 = this.f4008c;
                if (length < i13 + i12) {
                    this.f4010e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f4010e, this.f4008c, i12);
                this.f4008c += i12;
            }
        }

        public boolean b(int i10, int i11) {
            int i12 = this.f4007b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f4008c -= i11;
                                this.f4006a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            M0.m.h("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.f4009d = this.f4008c;
                            this.f4007b = 4;
                        }
                    } else if (i10 > 31) {
                        M0.m.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f4007b = 3;
                    }
                } else if (i10 != 181) {
                    M0.m.h("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f4007b = 2;
                }
            } else if (i10 == 176) {
                this.f4007b = 1;
                this.f4006a = true;
            }
            byte[] bArr = f4005f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f4006a = false;
            this.f4008c = 0;
            this.f4007b = 0;
        }
    }

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f4011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f4015e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4016f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f4017g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f4018h;

        public b(O o10) {
            this.f4011a = o10;
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f4013c) {
                int i12 = this.f4016f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f4016f = i12 + (i11 - i10);
                } else {
                    this.f4014d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f4013c = false;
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
        public void b(long j10, int i10, boolean z10) {
            C1466a.g(this.f4018h != -9223372036854775807L);
            if (this.f4015e == 182 && z10 && this.f4012b) {
                this.f4011a.c(this.f4018h, this.f4014d ? 1 : 0, (int) (j10 - this.f4017g), i10, null);
            }
            if (this.f4015e != 179) {
                this.f4017g = j10;
            }
        }

        public void c(int i10, long j10) {
            this.f4015e = i10;
            this.f4014d = false;
            this.f4012b = i10 == 182 || i10 == 179;
            this.f4013c = i10 == 182;
            this.f4016f = 0;
            this.f4018h = j10;
        }

        public void d() {
            this.f4012b = false;
            this.f4013c = false;
            this.f4014d = false;
            this.f4015e = -1;
        }
    }

    o(M m10) {
        this.f3994a = m10;
        if (m10 != null) {
            this.f3998e = new w(178, 128);
            this.f3995b = new M0.v();
        } else {
            this.f3998e = null;
            this.f3995b = null;
        }
    }

    private static J0.r b(a aVar, int i10, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f4010e, aVar.f4008c);
        M0.u uVar = new M0.u(bArrCopyOf);
        uVar.s(i10);
        uVar.s(4);
        uVar.q();
        uVar.r(8);
        if (uVar.g()) {
            uVar.r(4);
            uVar.r(3);
        }
        int iH = uVar.h(4);
        float f10 = 1.0f;
        if (iH == 15) {
            int iH2 = uVar.h(8);
            int iH3 = uVar.h(8);
            if (iH3 == 0) {
                M0.m.h("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = iH2 / iH3;
            }
        } else {
            float[] fArr = f3993l;
            if (iH < fArr.length) {
                f10 = fArr[iH];
            } else {
                M0.m.h("H263Reader", "Invalid aspect ratio");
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
            M0.m.h("H263Reader", "Unhandled video object layer shape");
        }
        uVar.q();
        int iH4 = uVar.h(16);
        uVar.q();
        if (uVar.g()) {
            if (iH4 == 0) {
                M0.m.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iH4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                uVar.r(i11);
            }
        }
        uVar.q();
        int iH5 = uVar.h(13);
        uVar.q();
        int iH6 = uVar.h(13);
        uVar.q();
        uVar.q();
        return new J0.r.b().a0(str).o0("video/mp4v-es").t0(iH5).Y(iH6).k0(f10).b0(Collections.singletonList(bArrCopyOf)).K();
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        C1466a.i(this.f3999f);
        C1466a.i(this.f4002i);
        int iF = vVar.f();
        int iG = vVar.g();
        byte[] bArrE = vVar.e();
        this.f4000g += (long) vVar.a();
        this.f4002i.d(vVar, vVar.a());
        while (true) {
            int iC = N0.d.c(bArrE, iF, iG, this.f3996c);
            if (iC == iG) {
                break;
            }
            int i10 = iC + 3;
            int i11 = vVar.e()[i10] & 255;
            int i12 = iC - iF;
            int i13 = 0;
            if (!this.f4003j) {
                if (i12 > 0) {
                    this.f3997d.a(bArrE, iF, iC);
                }
                if (this.f3997d.b(i11, i12 < 0 ? -i12 : 0)) {
                    O o10 = this.f4002i;
                    a aVar = this.f3997d;
                    o10.f(b(aVar, aVar.f4009d, (String) C1466a.e(this.f4001h)));
                    this.f4003j = true;
                }
            }
            this.f3999f.a(bArrE, iF, iC);
            w wVar = this.f3998e;
            if (wVar != null) {
                if (i12 > 0) {
                    wVar.a(bArrE, iF, iC);
                } else {
                    i13 = -i12;
                }
                if (this.f3998e.b(i13)) {
                    w wVar2 = this.f3998e;
                    ((M0.v) M0.G.h(this.f3995b)).S(this.f3998e.f4168d, N0.d.r(wVar2.f4168d, wVar2.f4169e));
                    ((M) M0.G.h(this.f3994a)).a(this.f4004k, this.f3995b);
                }
                if (i11 == 178 && vVar.e()[iC + 2] == 1) {
                    this.f3998e.e(i11);
                }
            }
            int i14 = iG - iC;
            this.f3999f.b(this.f4000g - ((long) i14), i14, this.f4003j);
            this.f3999f.c(i11, this.f4004k);
            iF = i10;
        }
        if (!this.f4003j) {
            this.f3997d.a(bArrE, iF, iG);
        }
        this.f3999f.a(bArrE, iF, iG);
        w wVar3 = this.f3998e;
        if (wVar3 != null) {
            wVar3.a(bArrE, iF, iG);
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        N0.d.a(this.f3996c);
        this.f3997d.c();
        b bVar = this.f3999f;
        if (bVar != null) {
            bVar.d();
        }
        w wVar = this.f3998e;
        if (wVar != null) {
            wVar.d();
        }
        this.f4000g = 0L;
        this.f4004k = -9223372036854775807L;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
        C1466a.i(this.f3999f);
        if (z10) {
            this.f3999f.b(this.f4000g, 0, this.f4003j);
            this.f3999f.d();
        }
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f4001h = dVar.b();
        O oS = rVar.s(dVar.c(), 2);
        this.f4002i = oS;
        this.f3999f = new b(oS);
        M m10 = this.f3994a;
        if (m10 != null) {
            m10.b(rVar, dVar);
        }
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f4004k = j10;
    }
}
