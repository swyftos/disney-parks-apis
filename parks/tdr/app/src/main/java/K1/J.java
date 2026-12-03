package K1;

import N0.C0574a;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: TsExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class J implements InterfaceC1161p {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Deprecated
    public static final p023e1.u f2277v = new p023e1.u() { // from class: K1.I
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return J.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<N0.B> f2281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N0.v f2282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseIntArray f2283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final K.c f2284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B1.r.a f2285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseArray<K> f2286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SparseBooleanArray f2287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SparseBooleanArray f2288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final H f2289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private G f2290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p023e1.r f2291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private K f2296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2298u;

    public J(int i5, B1.r.a aVar) {
        this(1, i5, aVar, new N0.B(0L), new C0415j(0), 112800);
    }

    private void A() {
        this.f2287j.clear();
        this.f2286i.clear();
        SparseArray<K> sparseArrayB = this.f2284g.b();
        int size = sparseArrayB.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f2286i.put(sparseArrayB.keyAt(i5), sparseArrayB.valueAt(i5));
        }
        this.f2286i.put(0, new E(new a()));
        this.f2296s = null;
    }

    private boolean B(int i5) {
        return this.f2278a == 2 || this.f2293p || !this.f2288k.get(i5, false);
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new J(1, B1.r.a.f187a)};
    }

    static /* synthetic */ int n(J j5) {
        int i5 = j5.f2292o;
        j5.f2292o = i5 + 1;
        return i5;
    }

    private boolean x(InterfaceC1162q interfaceC1162q) throws IOException {
        byte[] bArrE = this.f2282e.e();
        if (9400 - this.f2282e.f() < 188) {
            int iA = this.f2282e.a();
            if (iA > 0) {
                System.arraycopy(bArrE, this.f2282e.f(), bArrE, 0, iA);
            }
            this.f2282e.S(bArrE, iA);
        }
        while (this.f2282e.a() < 188) {
            int iG = this.f2282e.g();
            int iC = interfaceC1162q.c(bArrE, iG, 9400 - iG);
            if (iC == -1) {
                return false;
            }
            this.f2282e.T(iG + iC);
        }
        return true;
    }

    private int y() throws ParserException {
        int iF = this.f2282e.f();
        int iG = this.f2282e.g();
        int iA = L.a(this.f2282e.e(), iF, iG);
        this.f2282e.U(iA);
        int i5 = iA + 188;
        if (i5 <= iG) {
            this.f2297t = 0;
            return i5;
        }
        int i6 = this.f2297t + (iA - iF);
        this.f2297t = i6;
        if (this.f2278a != 2 || i6 <= 376) {
            return i5;
        }
        throw ParserException.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    private void z(long j5) {
        if (this.f2294q) {
            return;
        }
        this.f2294q = true;
        if (this.f2289l.b() == -9223372036854775807L) {
            this.f2291n.q(new e1.J.b(this.f2289l.b()));
            return;
        }
        G g5 = new G(this.f2289l.c(), this.f2289l.b(), j5, this.f2298u, this.f2280c);
        this.f2290m = g5;
        this.f2291n.q(g5.b());
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        G g5;
        C0574a.g(this.f2278a != 2);
        int size = this.f2281d.size();
        for (int i5 = 0; i5 < size; i5++) {
            N0.B b5 = this.f2281d.get(i5);
            boolean z4 = b5.f() == -9223372036854775807L;
            if (!z4) {
                long jD = b5.d();
                z4 = (jD == -9223372036854775807L || jD == 0 || jD == j6) ? false : true;
            }
            if (z4) {
                b5.i(j6);
            }
        }
        if (j6 != 0 && (g5 = this.f2290m) != null) {
            g5.h(j6);
        }
        this.f2282e.Q(0);
        this.f2283f.clear();
        for (int i6 = 0; i6 < this.f2286i.size(); i6++) {
            this.f2286i.valueAt(i6).b();
        }
        this.f2297t = 0;
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        byte[] bArrE = this.f2282e.e();
        interfaceC1162q.o(bArrE, 0, 940);
        for (int i5 = 0; i5 < 188; i5++) {
            int i6 = 0;
            while (true) {
                if (i6 >= 5) {
                    interfaceC1162q.m(i5);
                    return true;
                }
                if (bArrE[(i6 * 188) + i5] != 71) {
                    break;
                }
                i6++;
            }
        }
        return false;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, p023e1.I i5) throws IOException {
        int i6;
        long jB = interfaceC1162q.b();
        boolean z4 = this.f2278a == 2;
        if (this.f2293p) {
            if (jB != -1 && !z4 && !this.f2289l.d()) {
                return this.f2289l.e(interfaceC1162q, i5, this.f2298u);
            }
            z(jB);
            if (this.f2295r) {
                this.f2295r = false;
                b(0L, 0L);
                if (interfaceC1162q.getPosition() != 0) {
                    i5.f16994a = 0L;
                    return 1;
                }
            }
            G g5 = this.f2290m;
            if (g5 != null && g5.d()) {
                return this.f2290m.c(interfaceC1162q, i5);
            }
        }
        if (!x(interfaceC1162q)) {
            for (int i7 = 0; i7 < this.f2286i.size(); i7++) {
                K kValueAt = this.f2286i.valueAt(i7);
                if (kValueAt instanceof y) {
                    y yVar = (y) kValueAt;
                    if (yVar.d(z4)) {
                        yVar.c(new N0.v(), 1);
                    }
                }
            }
            return -1;
        }
        int iY = y();
        int iG = this.f2282e.g();
        if (iY > iG) {
            return 0;
        }
        int iQ = this.f2282e.q();
        if ((8388608 & iQ) != 0) {
            this.f2282e.U(iY);
            return 0;
        }
        int i8 = (4194304 & iQ) != 0 ? 1 : 0;
        int i9 = (2096896 & iQ) >> 8;
        boolean z5 = (iQ & 32) != 0;
        K k5 = (iQ & 16) != 0 ? this.f2286i.get(i9) : null;
        if (k5 == null) {
            this.f2282e.U(iY);
            return 0;
        }
        if (this.f2278a != 2) {
            int i10 = iQ & 15;
            i6 = 0;
            int i11 = this.f2283f.get(i9, i10 - 1);
            this.f2283f.put(i9, i10);
            if (i11 == i10) {
                this.f2282e.U(iY);
                return 0;
            }
            if (i10 != ((i11 + 1) & 15)) {
                k5.b();
            }
        } else {
            i6 = 0;
        }
        if (z5) {
            int iH = this.f2282e.H();
            i8 |= (this.f2282e.H() & 64) != 0 ? 2 : i6;
            this.f2282e.V(iH - 1);
        }
        boolean z6 = this.f2293p;
        if (B(i9)) {
            this.f2282e.T(iY);
            k5.c(this.f2282e, i8);
            this.f2282e.T(iG);
        }
        if (this.f2278a != 2 && !z6 && this.f2293p && jB != -1) {
            this.f2295r = true;
        }
        this.f2282e.U(iY);
        return i6;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        if ((this.f2279b & 1) == 0) {
            rVar = new B1.t(rVar, this.f2285h);
        }
        this.f2291n = rVar;
    }

    public J(int i5, int i6, B1.r.a aVar, N0.B b5, K.c cVar, int i7) {
        this.f2284g = (K.c) C0574a.e(cVar);
        this.f2280c = i7;
        this.f2278a = i5;
        this.f2279b = i6;
        this.f2285h = aVar;
        if (i5 == 1 || i5 == 2) {
            this.f2281d = Collections.singletonList(b5);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f2281d = arrayList;
            arrayList.add(b5);
        }
        this.f2282e = new N0.v(new byte[9400], 0);
        this.f2287j = new SparseBooleanArray();
        this.f2288k = new SparseBooleanArray();
        this.f2286i = new SparseArray<>();
        this.f2283f = new SparseIntArray();
        this.f2289l = new H(i7);
        this.f2291n = p023e1.r.f17163a0;
        this.f2298u = -1;
        A();
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N0.u f2299a = new N0.u(new byte[4]);

        public a() {
        }

        @Override // K1.D
        public void c(N0.v vVar) {
            if (vVar.H() == 0 && (vVar.H() & 128) != 0) {
                vVar.V(6);
                int iA = vVar.a() / 4;
                for (int i5 = 0; i5 < iA; i5++) {
                    vVar.k(this.f2299a, 4);
                    int iH = this.f2299a.h(16);
                    this.f2299a.r(3);
                    if (iH == 0) {
                        this.f2299a.r(13);
                    } else {
                        int iH2 = this.f2299a.h(13);
                        if (J.this.f2286i.get(iH2) == null) {
                            J.this.f2286i.put(iH2, new E(J.this.new b(iH2)));
                            J.n(J.this);
                        }
                    }
                }
                if (J.this.f2278a != 2) {
                    J.this.f2286i.remove(0);
                }
            }
        }

        @Override // K1.D
        public void a(N0.B b5, p023e1.r rVar, K.d dVar) {
        }
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class b implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N0.u f2301a = new N0.u(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<K> f2302b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f2303c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f2304d;

        public b(int i5) {
            this.f2304d = i5;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0047  */
        /* JADX WARN: Code duplicated, block: B:24:0x0059  */
        /* JADX WARN: Code duplicated, block: B:27:0x0060  */
        private K.b b(N0.v vVar, int i5) {
            int i6;
            int iF = vVar.f();
            int i7 = i5 + iF;
            int i8 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iH = 0;
            while (vVar.f() < i7) {
                int iH2 = vVar.H();
                int iF2 = vVar.f() + vVar.H();
                if (iF2 > i7) {
                    break;
                }
                if (iH2 == 5) {
                    long J4 = vVar.J();
                    if (J4 == 1094921523) {
                        i8 = 129;
                    } else if (J4 == 1161904947) {
                        i8 = 135;
                    } else if (J4 == 1094921524) {
                        i8 = 172;
                    } else if (J4 == 1212503619) {
                        i8 = 36;
                    }
                } else if (iH2 == 106) {
                    i8 = 129;
                } else if (iH2 == 122) {
                    i8 = 135;
                } else if (iH2 == 127) {
                    int iH3 = vVar.H();
                    if (iH3 == 21) {
                        i8 = 172;
                    } else if (iH3 == 14) {
                        i8 = 136;
                    } else if (iH3 == 33) {
                        i8 = 139;
                    }
                } else {
                    if (iH2 == 123) {
                        i6 = 138;
                    } else if (iH2 == 10) {
                        String strTrim = vVar.E(3).trim();
                        iH = vVar.H();
                        str = strTrim;
                    } else if (iH2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (vVar.f() < iF2) {
                            String strTrim2 = vVar.E(3).trim();
                            int iH4 = vVar.H();
                            byte[] bArr = new byte[4];
                            vVar.l(bArr, 0, 4);
                            arrayList2.add(new K.a(strTrim2, iH4, bArr));
                        }
                        arrayList = arrayList2;
                        i8 = 89;
                    } else if (iH2 == 111) {
                        i6 = 257;
                    }
                    i8 = i6;
                }
                vVar.V(iF2 - vVar.f());
            }
            vVar.U(i7);
            return new K.b(i8, str, iH, arrayList, Arrays.copyOfRange(vVar.e(), iF, i7));
        }

        @Override // K1.D
        public void c(N0.v vVar) {
            N0.B b5;
            if (vVar.H() != 2) {
                return;
            }
            if (J.this.f2278a == 1 || J.this.f2278a == 2 || J.this.f2292o == 1) {
                b5 = (N0.B) J.this.f2281d.get(0);
            } else {
                b5 = new N0.B(((N0.B) J.this.f2281d.get(0)).d());
                J.this.f2281d.add(b5);
            }
            if ((vVar.H() & 128) == 0) {
                return;
            }
            vVar.V(1);
            int iN = vVar.N();
            int i5 = 3;
            vVar.V(3);
            vVar.k(this.f2301a, 2);
            this.f2301a.r(3);
            int i6 = 13;
            J.this.f2298u = this.f2301a.h(13);
            vVar.k(this.f2301a, 2);
            int i7 = 4;
            this.f2301a.r(4);
            vVar.V(this.f2301a.h(12));
            if (J.this.f2278a == 2 && J.this.f2296s == null) {
                K.b bVar = new K.b(21, null, 0, null, N0.G.f3057f);
                J j5 = J.this;
                j5.f2296s = j5.f2284g.a(21, bVar);
                if (J.this.f2296s != null) {
                    J.this.f2296s.a(b5, J.this.f2291n, new K.d(iN, 21, 8192));
                }
            }
            this.f2302b.clear();
            this.f2303c.clear();
            int iA = vVar.a();
            while (iA > 0) {
                vVar.k(this.f2301a, 5);
                int iH = this.f2301a.h(8);
                this.f2301a.r(i5);
                int iH2 = this.f2301a.h(i6);
                this.f2301a.r(i7);
                int iH3 = this.f2301a.h(12);
                K.b bVarB = b(vVar, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarB.f2309a;
                }
                iA -= iH3 + 5;
                int i8 = J.this.f2278a == 2 ? iH : iH2;
                if (!J.this.f2287j.get(i8)) {
                    K kA = (J.this.f2278a == 2 && iH == 21) ? J.this.f2296s : J.this.f2284g.a(iH, bVarB);
                    if (J.this.f2278a != 2 || iH2 < this.f2303c.get(i8, 8192)) {
                        this.f2303c.put(i8, iH2);
                        this.f2302b.put(i8, kA);
                    }
                }
                i5 = 3;
                i7 = 4;
                i6 = 13;
            }
            int size = this.f2303c.size();
            for (int i9 = 0; i9 < size; i9++) {
                int iKeyAt = this.f2303c.keyAt(i9);
                int iValueAt = this.f2303c.valueAt(i9);
                J.this.f2287j.put(iKeyAt, true);
                J.this.f2288k.put(iValueAt, true);
                K kValueAt = this.f2302b.valueAt(i9);
                if (kValueAt != null) {
                    if (kValueAt != J.this.f2296s) {
                        kValueAt.a(b5, J.this.f2291n, new K.d(iN, iKeyAt, 8192));
                    }
                    J.this.f2286i.put(iValueAt, kValueAt);
                }
            }
            if (J.this.f2278a == 2) {
                if (J.this.f2293p) {
                    return;
                }
                J.this.f2291n.n();
                J.this.f2292o = 0;
                J.this.f2293p = true;
                return;
            }
            J.this.f2286i.remove(this.f2304d);
            J j6 = J.this;
            j6.f2292o = j6.f2278a == 1 ? 0 : J.this.f2292o - 1;
            if (J.this.f2292o == 0) {
                J.this.f2291n.n();
                J.this.f2293p = true;
            }
        }

        @Override // K1.D
        public void a(N0.B b5, p023e1.r rVar, K.d dVar) {
        }
    }
}
