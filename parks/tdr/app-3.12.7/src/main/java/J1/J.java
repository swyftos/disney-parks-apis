package J1;

import M0.C1466a;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: TsExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class J implements InterfaceC3281p {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Deprecated
    public static final p042d1.u f3832v = new p042d1.u() { // from class: J1.I
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return J.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<M0.B> f3836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final M0.v f3837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseIntArray f3838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final K.c f3839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final A1.r.a f3840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseArray<K> f3841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SparseBooleanArray f3842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SparseBooleanArray f3843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final H f3844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private G f3845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p042d1.r f3846n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3849q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3850r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private K f3851s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f3852t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3853u;

    public J(int i10, A1.r.a aVar) {
        this(1, i10, aVar, new M0.B(0L), new C0903j(0), 112800);
    }

    private void A() {
        this.f3842j.clear();
        this.f3841i.clear();
        SparseArray<K> sparseArrayA = this.f3839g.a();
        int size = sparseArrayA.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3841i.put(sparseArrayA.keyAt(i10), sparseArrayA.valueAt(i10));
        }
        this.f3841i.put(0, new E(new a()));
        this.f3851s = null;
    }

    private boolean B(int i10) {
        return this.f3833a == 2 || this.f3848p || !this.f3843k.get(i10, false);
    }

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new J(1, A1.r.a.f81a)};
    }

    static /* synthetic */ int n(J j10) {
        int i10 = j10.f3847o;
        j10.f3847o = i10 + 1;
        return i10;
    }

    private boolean x(InterfaceC3282q interfaceC3282q) throws IOException {
        byte[] bArrE = this.f3837e.e();
        if (9400 - this.f3837e.f() < 188) {
            int iA = this.f3837e.a();
            if (iA > 0) {
                System.arraycopy(bArrE, this.f3837e.f(), bArrE, 0, iA);
            }
            this.f3837e.S(bArrE, iA);
        }
        while (this.f3837e.a() < 188) {
            int iG = this.f3837e.g();
            int iC = interfaceC3282q.c(bArrE, iG, 9400 - iG);
            if (iC == -1) {
                return false;
            }
            this.f3837e.T(iG + iC);
        }
        return true;
    }

    private int y() throws ParserException {
        int iF = this.f3837e.f();
        int iG = this.f3837e.g();
        int iA = L.a(this.f3837e.e(), iF, iG);
        this.f3837e.U(iA);
        int i10 = iA + 188;
        if (i10 <= iG) {
            this.f3852t = 0;
            return i10;
        }
        int i11 = this.f3852t + (iA - iF);
        this.f3852t = i11;
        if (this.f3833a != 2 || i11 <= 376) {
            return i10;
        }
        throw ParserException.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    private void z(long j10) {
        if (this.f3849q) {
            return;
        }
        this.f3849q = true;
        if (this.f3844l.b() == -9223372036854775807L) {
            this.f3846n.k(new d1.J.b(this.f3844l.b()));
            return;
        }
        G g10 = new G(this.f3844l.c(), this.f3844l.b(), j10, this.f3853u, this.f3835c);
        this.f3845m = g10;
        this.f3846n.k(g10.b());
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        G g10;
        C1466a.g(this.f3833a != 2);
        int size = this.f3836d.size();
        for (int i10 = 0; i10 < size; i10++) {
            M0.B b10 = this.f3836d.get(i10);
            boolean z10 = b10.f() == -9223372036854775807L;
            if (!z10) {
                long jD = b10.d();
                z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
            }
            if (z10) {
                b10.i(j11);
            }
        }
        if (j11 != 0 && (g10 = this.f3845m) != null) {
            g10.h(j11);
        }
        this.f3837e.Q(0);
        this.f3838f.clear();
        for (int i11 = 0; i11 < this.f3841i.size(); i11++) {
            this.f3841i.valueAt(i11).c();
        }
        this.f3852t = 0;
    }

    @Override // p042d1.InterfaceC3281p
    public void c(p042d1.r rVar) {
        if ((this.f3834b & 1) == 0) {
            rVar = new A1.t(rVar, this.f3840h);
        }
        this.f3846n = rVar;
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, p042d1.I i10) throws IOException {
        int i11;
        long jB = interfaceC3282q.b();
        boolean z10 = this.f3833a == 2;
        if (this.f3848p) {
            if (jB != -1 && !z10 && !this.f3844l.d()) {
                return this.f3844l.e(interfaceC3282q, i10, this.f3853u);
            }
            z(jB);
            if (this.f3850r) {
                this.f3850r = false;
                b(0L, 0L);
                if (interfaceC3282q.getPosition() != 0) {
                    i10.f32501a = 0L;
                    return 1;
                }
            }
            G g10 = this.f3845m;
            if (g10 != null && g10.d()) {
                return this.f3845m.c(interfaceC3282q, i10);
            }
        }
        if (!x(interfaceC3282q)) {
            for (int i12 = 0; i12 < this.f3841i.size(); i12++) {
                K kValueAt = this.f3841i.valueAt(i12);
                if (kValueAt instanceof y) {
                    y yVar = (y) kValueAt;
                    if (yVar.d(z10)) {
                        yVar.a(new M0.v(), 1);
                    }
                }
            }
            return -1;
        }
        int iY = y();
        int iG = this.f3837e.g();
        if (iY > iG) {
            return 0;
        }
        int iQ = this.f3837e.q();
        if ((8388608 & iQ) != 0) {
            this.f3837e.U(iY);
            return 0;
        }
        int i13 = (4194304 & iQ) != 0 ? 1 : 0;
        int i14 = (2096896 & iQ) >> 8;
        boolean z11 = (iQ & 32) != 0;
        K k10 = (iQ & 16) != 0 ? this.f3841i.get(i14) : null;
        if (k10 == null) {
            this.f3837e.U(iY);
            return 0;
        }
        if (this.f3833a != 2) {
            int i15 = iQ & 15;
            i11 = 0;
            int i16 = this.f3838f.get(i14, i15 - 1);
            this.f3838f.put(i14, i15);
            if (i16 == i15) {
                this.f3837e.U(iY);
                return 0;
            }
            if (i15 != ((i16 + 1) & 15)) {
                k10.c();
            }
        } else {
            i11 = 0;
        }
        if (z11) {
            int iH = this.f3837e.H();
            i13 |= (this.f3837e.H() & 64) != 0 ? 2 : i11;
            this.f3837e.V(iH - 1);
        }
        boolean z12 = this.f3848p;
        if (B(i14)) {
            this.f3837e.T(iY);
            k10.a(this.f3837e, i13);
            this.f3837e.T(iG);
        }
        if (this.f3833a != 2 && !z12 && this.f3848p && jB != -1) {
            this.f3850r = true;
        }
        this.f3837e.U(iY);
        return i11;
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        byte[] bArrE = this.f3837e.e();
        interfaceC3282q.o(bArrE, 0, 940);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    interfaceC3282q.m(i10);
                    return true;
                }
                if (bArrE[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    public J(int i10, int i11, A1.r.a aVar, M0.B b10, K.c cVar, int i12) {
        this.f3839g = (K.c) C1466a.e(cVar);
        this.f3835c = i12;
        this.f3833a = i10;
        this.f3834b = i11;
        this.f3840h = aVar;
        if (i10 == 1 || i10 == 2) {
            this.f3836d = Collections.singletonList(b10);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f3836d = arrayList;
            arrayList.add(b10);
        }
        this.f3837e = new M0.v(new byte[9400], 0);
        this.f3842j = new SparseBooleanArray();
        this.f3843k = new SparseBooleanArray();
        this.f3841i = new SparseArray<>();
        this.f3838f = new SparseIntArray();
        this.f3844l = new H(i12);
        this.f3846n = p042d1.r.f32670a0;
        this.f3853u = -1;
        A();
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final M0.u f3854a = new M0.u(new byte[4]);

        public a() {
        }

        @Override // J1.D
        public void a(M0.v vVar) {
            if (vVar.H() == 0 && (vVar.H() & 128) != 0) {
                vVar.V(6);
                int iA = vVar.a() / 4;
                for (int i10 = 0; i10 < iA; i10++) {
                    vVar.k(this.f3854a, 4);
                    int iH = this.f3854a.h(16);
                    this.f3854a.r(3);
                    if (iH == 0) {
                        this.f3854a.r(13);
                    } else {
                        int iH2 = this.f3854a.h(13);
                        if (J.this.f3841i.get(iH2) == null) {
                            J.this.f3841i.put(iH2, new E(J.this.new b(iH2)));
                            J.n(J.this);
                        }
                    }
                }
                if (J.this.f3833a != 2) {
                    J.this.f3841i.remove(0);
                }
            }
        }

        @Override // J1.D
        public void b(M0.B b10, p042d1.r rVar, K.d dVar) {
        }
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class b implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final M0.u f3856a = new M0.u(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<K> f3857b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f3858c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3859d;

        public b(int i10) {
            this.f3859d = i10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0047  */
        /* JADX WARN: Code duplicated, block: B:24:0x0059  */
        /* JADX WARN: Code duplicated, block: B:27:0x0060  */
        private K.b c(M0.v vVar, int i10) {
            int i11;
            int iF = vVar.f();
            int i12 = i10 + iF;
            int i13 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iH = 0;
            while (vVar.f() < i12) {
                int iH2 = vVar.H();
                int iF2 = vVar.f() + vVar.H();
                if (iF2 > i12) {
                    break;
                }
                if (iH2 == 5) {
                    long J10 = vVar.J();
                    if (J10 == 1094921523) {
                        i13 = 129;
                    } else if (J10 == 1161904947) {
                        i13 = 135;
                    } else if (J10 == 1094921524) {
                        i13 = 172;
                    } else if (J10 == 1212503619) {
                        i13 = 36;
                    }
                } else if (iH2 == 106) {
                    i13 = 129;
                } else if (iH2 == 122) {
                    i13 = 135;
                } else if (iH2 == 127) {
                    int iH3 = vVar.H();
                    if (iH3 == 21) {
                        i13 = 172;
                    } else if (iH3 == 14) {
                        i13 = 136;
                    } else if (iH3 == 33) {
                        i13 = 139;
                    }
                } else {
                    if (iH2 == 123) {
                        i11 = 138;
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
                        i13 = 89;
                    } else if (iH2 == 111) {
                        i11 = 257;
                    }
                    i13 = i11;
                }
                vVar.V(iF2 - vVar.f());
            }
            vVar.U(i12);
            return new K.b(i13, str, iH, arrayList, Arrays.copyOfRange(vVar.e(), iF, i12));
        }

        @Override // J1.D
        public void a(M0.v vVar) {
            M0.B b10;
            if (vVar.H() != 2) {
                return;
            }
            if (J.this.f3833a == 1 || J.this.f3833a == 2 || J.this.f3847o == 1) {
                b10 = (M0.B) J.this.f3836d.get(0);
            } else {
                b10 = new M0.B(((M0.B) J.this.f3836d.get(0)).d());
                J.this.f3836d.add(b10);
            }
            if ((vVar.H() & 128) == 0) {
                return;
            }
            vVar.V(1);
            int iN = vVar.N();
            int i10 = 3;
            vVar.V(3);
            vVar.k(this.f3856a, 2);
            this.f3856a.r(3);
            int i11 = 13;
            J.this.f3853u = this.f3856a.h(13);
            vVar.k(this.f3856a, 2);
            int i12 = 4;
            this.f3856a.r(4);
            vVar.V(this.f3856a.h(12));
            if (J.this.f3833a == 2 && J.this.f3851s == null) {
                K.b bVar = new K.b(21, null, 0, null, M0.G.f7404f);
                J j10 = J.this;
                j10.f3851s = j10.f3839g.b(21, bVar);
                if (J.this.f3851s != null) {
                    J.this.f3851s.b(b10, J.this.f3846n, new K.d(iN, 21, 8192));
                }
            }
            this.f3857b.clear();
            this.f3858c.clear();
            int iA = vVar.a();
            while (iA > 0) {
                vVar.k(this.f3856a, 5);
                int iH = this.f3856a.h(8);
                this.f3856a.r(i10);
                int iH2 = this.f3856a.h(i11);
                this.f3856a.r(i12);
                int iH3 = this.f3856a.h(12);
                K.b bVarC = c(vVar, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarC.f3864a;
                }
                iA -= iH3 + 5;
                int i13 = J.this.f3833a == 2 ? iH : iH2;
                if (!J.this.f3842j.get(i13)) {
                    K kB = (J.this.f3833a == 2 && iH == 21) ? J.this.f3851s : J.this.f3839g.b(iH, bVarC);
                    if (J.this.f3833a != 2 || iH2 < this.f3858c.get(i13, 8192)) {
                        this.f3858c.put(i13, iH2);
                        this.f3857b.put(i13, kB);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f3858c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f3858c.keyAt(i14);
                int iValueAt = this.f3858c.valueAt(i14);
                J.this.f3842j.put(iKeyAt, true);
                J.this.f3843k.put(iValueAt, true);
                K kValueAt = this.f3857b.valueAt(i14);
                if (kValueAt != null) {
                    if (kValueAt != J.this.f3851s) {
                        kValueAt.b(b10, J.this.f3846n, new K.d(iN, iKeyAt, 8192));
                    }
                    J.this.f3841i.put(iValueAt, kValueAt);
                }
            }
            if (J.this.f3833a == 2) {
                if (J.this.f3848p) {
                    return;
                }
                J.this.f3846n.n();
                J.this.f3847o = 0;
                J.this.f3848p = true;
                return;
            }
            J.this.f3841i.remove(this.f3859d);
            J j11 = J.this;
            j11.f3847o = j11.f3833a == 1 ? 0 : J.this.f3847o - 1;
            if (J.this.f3847o == 0) {
                J.this.f3846n.n();
                J.this.f3848p = true;
            }
        }

        @Override // J1.D
        public void b(M0.B b10, p042d1.r rVar, K.d dVar) {
        }
    }
}
