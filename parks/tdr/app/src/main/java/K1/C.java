package K1;

import N0.C0574a;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: PsExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C implements InterfaceC1161p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p023e1.u f2236l = new p023e1.u() { // from class: K1.B
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return C.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.B f2237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<a> f2238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N0.v f2239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f2240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private z f2245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p023e1.r f2246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2247k;

    /* JADX INFO: compiled from: PsExtractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0418m f2248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final N0.B f2249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final N0.u f2250c = new N0.u(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2251d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2252e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f2253f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f2254g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f2255h;

        public a(InterfaceC0418m interfaceC0418m, N0.B b5) {
            this.f2248a = interfaceC0418m;
            this.f2249b = b5;
        }

        private void b() {
            this.f2250c.r(8);
            this.f2251d = this.f2250c.g();
            this.f2252e = this.f2250c.g();
            this.f2250c.r(6);
            this.f2254g = this.f2250c.h(8);
        }

        private void c() {
            this.f2255h = 0L;
            if (this.f2251d) {
                this.f2250c.r(4);
                long jH = ((long) this.f2250c.h(3)) << 30;
                this.f2250c.r(1);
                long jH2 = jH | ((long) (this.f2250c.h(15) << 15));
                this.f2250c.r(1);
                long jH3 = jH2 | ((long) this.f2250c.h(15));
                this.f2250c.r(1);
                if (!this.f2253f && this.f2252e) {
                    this.f2250c.r(4);
                    long jH4 = ((long) this.f2250c.h(3)) << 30;
                    this.f2250c.r(1);
                    long jH5 = jH4 | ((long) (this.f2250c.h(15) << 15));
                    this.f2250c.r(1);
                    long jH6 = jH5 | ((long) this.f2250c.h(15));
                    this.f2250c.r(1);
                    this.f2249b.b(jH6);
                    this.f2253f = true;
                }
                this.f2255h = this.f2249b.b(jH3);
            }
        }

        public void a(N0.v vVar) throws ParserException {
            vVar.l(this.f2250c.f3120a, 0, 3);
            this.f2250c.p(0);
            b();
            vVar.l(this.f2250c.f3120a, 0, this.f2254g);
            this.f2250c.p(0);
            c();
            this.f2248a.f(this.f2255h, 4);
            this.f2248a.c(vVar);
            this.f2248a.e(false);
        }

        public void d() {
            this.f2253f = false;
            this.f2248a.b();
        }
    }

    public C() {
        this(new N0.B(0L));
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new C()};
    }

    @RequiresNonNull({"output"})
    private void g(long j5) {
        if (this.f2247k) {
            return;
        }
        this.f2247k = true;
        if (this.f2240d.c() == -9223372036854775807L) {
            this.f2246j.q(new e1.J.b(this.f2240d.c()));
            return;
        }
        z zVar = new z(this.f2240d.d(), this.f2240d.c(), j5);
        this.f2245i = zVar;
        this.f2246j.q(zVar.b());
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        boolean z4 = this.f2237a.f() == -9223372036854775807L;
        if (!z4) {
            long jD = this.f2237a.d();
            z4 = (jD == -9223372036854775807L || jD == 0 || jD == j6) ? false : true;
        }
        if (z4) {
            this.f2237a.i(j6);
        }
        z zVar = this.f2245i;
        if (zVar != null) {
            zVar.h(j6);
        }
        for (int i5 = 0; i5 < this.f2238b.size(); i5++) {
            this.f2238b.valueAt(i5).d();
        }
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        byte[] bArr = new byte[14];
        interfaceC1162q.o(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC1162q.k(bArr[13] & 7);
        interfaceC1162q.o(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, p023e1.I i5) throws IOException {
        InterfaceC0418m nVar;
        C0574a.i(this.f2246j);
        long jB = interfaceC1162q.b();
        if (jB != -1 && !this.f2240d.e()) {
            return this.f2240d.g(interfaceC1162q, i5);
        }
        g(jB);
        z zVar = this.f2245i;
        if (zVar != null && zVar.d()) {
            return this.f2245i.c(interfaceC1162q, i5);
        }
        interfaceC1162q.g();
        long j5 = jB != -1 ? jB - interfaceC1162q.j() : -1L;
        if ((j5 != -1 && j5 < 4) || !interfaceC1162q.e(this.f2239c.e(), 0, 4, true)) {
            return -1;
        }
        this.f2239c.U(0);
        int iQ = this.f2239c.q();
        if (iQ == 441) {
            return -1;
        }
        if (iQ == 442) {
            interfaceC1162q.o(this.f2239c.e(), 0, 10);
            this.f2239c.U(9);
            interfaceC1162q.m((this.f2239c.H() & 7) + 14);
            return 0;
        }
        if (iQ == 443) {
            interfaceC1162q.o(this.f2239c.e(), 0, 2);
            this.f2239c.U(0);
            interfaceC1162q.m(this.f2239c.N() + 6);
            return 0;
        }
        if (((iQ & (-256)) >> 8) != 1) {
            interfaceC1162q.m(1);
            return 0;
        }
        int i6 = iQ & 255;
        a aVar = this.f2238b.get(i6);
        if (!this.f2241e) {
            if (aVar == null) {
                if (i6 == 189) {
                    nVar = new C0408c();
                    this.f2242f = true;
                    this.f2244h = interfaceC1162q.getPosition();
                } else if ((iQ & 224) == 192) {
                    nVar = new t();
                    this.f2242f = true;
                    this.f2244h = interfaceC1162q.getPosition();
                } else if ((iQ & 240) == 224) {
                    nVar = new n();
                    this.f2243g = true;
                    this.f2244h = interfaceC1162q.getPosition();
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.d(this.f2246j, new K.d(i6, 256));
                    aVar = new a(nVar, this.f2237a);
                    this.f2238b.put(i6, aVar);
                }
            }
            if (interfaceC1162q.getPosition() > ((this.f2242f && this.f2243g) ? this.f2244h + 8192 : 1048576L)) {
                this.f2241e = true;
                this.f2246j.n();
            }
        }
        interfaceC1162q.o(this.f2239c.e(), 0, 2);
        this.f2239c.U(0);
        int iN = this.f2239c.N() + 6;
        if (aVar == null) {
            interfaceC1162q.m(iN);
        } else {
            this.f2239c.Q(iN);
            interfaceC1162q.readFully(this.f2239c.e(), 0, iN);
            this.f2239c.U(6);
            aVar.a(this.f2239c);
            N0.v vVar = this.f2239c;
            vVar.T(vVar.b());
        }
        return 0;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        this.f2246j = rVar;
    }

    public C(N0.B b5) {
        this.f2237a = b5;
        this.f2239c = new N0.v(4096);
        this.f2238b = new SparseArray<>();
        this.f2240d = new A();
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
