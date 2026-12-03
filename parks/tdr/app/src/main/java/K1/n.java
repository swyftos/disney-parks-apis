package K1;

import N0.C0574a;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import p023e1.O;

/* JADX INFO: compiled from: H262Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n implements InterfaceC0418m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double[] f2416q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f2418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M f2419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final N0.v f2420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f2421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f2422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f2423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f2428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f2429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f2430n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2431o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2432p;

    /* JADX INFO: compiled from: H262Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f2433e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f2437d;

        public a(int i5) {
            this.f2437d = new byte[i5];
        }

        public void a(byte[] bArr, int i5, int i6) {
            if (this.f2434a) {
                int i7 = i6 - i5;
                byte[] bArr2 = this.f2437d;
                int length = bArr2.length;
                int i8 = this.f2435b;
                if (length < i8 + i7) {
                    this.f2437d = Arrays.copyOf(bArr2, (i8 + i7) * 2);
                }
                System.arraycopy(bArr, i5, this.f2437d, this.f2435b, i7);
                this.f2435b += i7;
            }
        }

        public boolean b(int i5, int i6) {
            if (this.f2434a) {
                int i7 = this.f2435b - i6;
                this.f2435b = i7;
                if (this.f2436c != 0 || i5 != 181) {
                    this.f2434a = false;
                    return true;
                }
                this.f2436c = i7;
            } else if (i5 == 179) {
                this.f2434a = true;
            }
            byte[] bArr = f2433e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f2434a = false;
            this.f2435b = 0;
            this.f2436c = 0;
        }
    }

    public n() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    private static Pair<K0.r, Long> a(a aVar, String str) {
        float f5;
        int i5;
        float f6;
        int i6;
        long j5;
        double[] dArr;
        double d5;
        int i7;
        int i8;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f2437d, aVar.f2435b);
        int i9 = bArrCopyOf[4] & 255;
        byte b5 = bArrCopyOf[5];
        int i10 = (i9 << 4) | ((b5 & 255) >> 4);
        int i11 = ((b5 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i12 = (bArrCopyOf[7] & 240) >> 4;
        if (i12 == 2) {
            f5 = i11 * 4;
            i5 = i10 * 3;
        } else {
            if (i12 != 3) {
                if (i12 != 4) {
                    f6 = 1.0f;
                } else {
                    f5 = i11 * 121;
                    i5 = i10 * 100;
                }
                K0.r rVarK = new K0.r.b().a0(str).o0("video/mpeg2").t0(i10).Y(i11).k0(f6).b0(Collections.singletonList(bArrCopyOf)).K();
                i6 = (bArrCopyOf[7] & 15) - 1;
                if (i6 >= 0) {
                    dArr = f2416q;
                    if (i6 < dArr.length) {
                        d5 = dArr[i6];
                        byte b6 = bArrCopyOf[aVar.f2436c + 9];
                        i7 = (b6 & 96) >> 5;
                        i8 = b6 & 31;
                        if (i7 != i8) {
                            d5 *= (((double) i7) + 1.0d) / ((double) (i8 + 1));
                        }
                        j5 = (long) (1000000.0d / d5);
                    } else {
                        j5 = 0;
                    }
                } else {
                    j5 = 0;
                }
                return Pair.create(rVarK, Long.valueOf(j5));
            }
            f5 = i11 * 16;
            i5 = i10 * 9;
        }
        f6 = f5 / i5;
        K0.r rVarK2 = new K0.r.b().a0(str).o0("video/mpeg2").t0(i10).Y(i11).k0(f6).b0(Collections.singletonList(bArrCopyOf)).K();
        i6 = (bArrCopyOf[7] & 15) - 1;
        if (i6 >= 0) {
            dArr = f2416q;
            if (i6 < dArr.length) {
                d5 = dArr[i6];
                byte b7 = bArrCopyOf[aVar.f2436c + 9];
                i7 = (b7 & 96) >> 5;
                i8 = b7 & 31;
                if (i7 != i8) {
                    d5 *= (((double) i7) + 1.0d) / ((double) (i8 + 1));
                }
                j5 = (long) (1000000.0d / d5);
            } else {
                j5 = 0;
            }
        } else {
            j5 = 0;
        }
        return Pair.create(rVarK2, Long.valueOf(j5));
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        O0.d.a(this.f2422f);
        this.f2423g.c();
        w wVar = this.f2421e;
        if (wVar != null) {
            wVar.d();
        }
        this.f2424h = 0L;
        this.f2425i = false;
        this.f2428l = -9223372036854775807L;
        this.f2430n = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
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
    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        boolean z4;
        int i5;
        C0574a.i(this.f2418b);
        int iF = vVar.f();
        int iG = vVar.g();
        byte[] bArrE = vVar.e();
        this.f2424h += (long) vVar.a();
        this.f2418b.e(vVar, vVar.a());
        while (true) {
            int iC = O0.d.c(bArrE, iF, iG, this.f2422f);
            if (iC == iG) {
                break;
            }
            int i6 = iC + 3;
            int i7 = vVar.e()[i6] & 255;
            int i8 = iC - iF;
            if (!this.f2426j) {
                if (i8 > 0) {
                    this.f2423g.a(bArrE, iF, iC);
                }
                if (this.f2423g.b(i7, i8 < 0 ? -i8 : 0)) {
                    Pair<K0.r, Long> pairA = a(this.f2423g, (String) C0574a.e(this.f2417a));
                    this.f2418b.a((K0.r) pairA.first);
                    this.f2427k = ((Long) pairA.second).longValue();
                    this.f2426j = true;
                }
            }
            w wVar = this.f2421e;
            if (wVar != null) {
                if (i8 > 0) {
                    wVar.a(bArrE, iF, iC);
                    i5 = 0;
                } else {
                    i5 = -i8;
                }
                if (this.f2421e.b(i5)) {
                    w wVar2 = this.f2421e;
                    ((N0.v) N0.G.h(this.f2420d)).S(this.f2421e.f2613d, O0.d.r(wVar2.f2613d, wVar2.f2614e));
                    ((M) N0.G.h(this.f2419c)).a(this.f2430n, this.f2420d);
                }
                if (i7 == 178 && vVar.e()[iC + 2] == 1) {
                    this.f2421e.e(i7);
                }
            }
            if (i7 == 0 || i7 == 179) {
                int i9 = iG - iC;
                if (this.f2432p && this.f2426j) {
                    long j5 = this.f2430n;
                    if (j5 != -9223372036854775807L) {
                        this.f2418b.b(j5, this.f2431o ? 1 : 0, ((int) (this.f2424h - this.f2429m)) - i9, i9, null);
                    }
                }
                if (!this.f2425i || this.f2432p) {
                    this.f2429m = this.f2424h - ((long) i9);
                    long j6 = this.f2428l;
                    if (j6 == -9223372036854775807L) {
                        long j7 = this.f2430n;
                        j6 = j7 != -9223372036854775807L ? j7 + this.f2427k : -9223372036854775807L;
                    }
                    this.f2430n = j6;
                    this.f2431o = false;
                    this.f2428l = -9223372036854775807L;
                    z4 = true;
                    this.f2425i = true;
                } else {
                    z4 = true;
                }
                this.f2432p = i7 == 0 ? z4 : false;
            } else {
                if (i7 == 184) {
                    this.f2431o = true;
                }
                iG = iG;
            }
            iG = iG;
            iF = i6;
        }
        if (!this.f2426j) {
            this.f2423g.a(bArrE, iF, iG);
        }
        w wVar3 = this.f2421e;
        if (wVar3 != null) {
            wVar3.a(bArrE, iF, iG);
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2417a = dVar.b();
        this.f2418b = rVar.s(dVar.c(), 2);
        M m5 = this.f2419c;
        if (m5 != null) {
            m5.b(rVar, dVar);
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
    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
        C0574a.i(this.f2418b);
        if (z4) {
            boolean z5 = this.f2431o;
            this.f2418b.b(this.f2430n, z5 ? 1 : 0, (int) (this.f2424h - this.f2429m), 0, null);
        }
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2428l = j5;
    }

    n(M m5) {
        this.f2419c = m5;
        this.f2422f = new boolean[4];
        this.f2423g = new a(128);
        if (m5 != null) {
            this.f2421e = new w(178, 128);
            this.f2420d = new N0.v();
        } else {
            this.f2421e = null;
            this.f2420d = null;
        }
        this.f2428l = -9223372036854775807L;
        this.f2430n = -9223372036854775807L;
    }
}
