package p048j1;

import K0.x;
import N0.C0574a;
import N0.G;
import N0.v;
import java.io.IOException;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.O;
import p023e1.r;
import p023e1.u;
import p023e1.w;
import p023e1.y;

/* JADX INFO: compiled from: FlacExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d implements InterfaceC1161p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final u f17855o = new u() { // from class: j1.c
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return d.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f17857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f17858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e1.v.a f17859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f17860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f17861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f17863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y f17864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f17867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f17868m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f17869n;

    public d() {
        this(0);
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new d()};
    }

    private long g(v vVar, boolean z4) {
        boolean zD;
        C0574a.e(this.f17864i);
        int iF = vVar.f();
        while (iF <= vVar.g() - 16) {
            vVar.U(iF);
            if (p023e1.v.d(vVar, this.f17864i, this.f17866k, this.f17859d)) {
                vVar.U(iF);
                return this.f17859d.f17165a;
            }
            iF++;
        }
        if (!z4) {
            vVar.U(iF);
            return -1L;
        }
        while (iF <= vVar.g() - this.f17865j) {
            vVar.U(iF);
            try {
                zD = p023e1.v.d(vVar, this.f17864i, this.f17866k, this.f17859d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (vVar.f() <= vVar.g() ? zD : false) {
                vVar.U(iF);
                return this.f17859d.f17165a;
            }
            iF++;
        }
        vVar.U(vVar.g());
        return -1L;
    }

    private void i(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f17866k = w.b(interfaceC1162q);
        ((r) G.h(this.f17860e)).q(j(interfaceC1162q.getPosition(), interfaceC1162q.b()));
        this.f17862g = 5;
    }

    private J j(long j5, long j6) {
        C0574a.e(this.f17864i);
        y yVar = this.f17864i;
        if (yVar.f17179k != null) {
            return new p023e1.x(yVar, j5);
        }
        if (j6 == -1 || yVar.f17178j <= 0) {
            return new J.b(yVar.f());
        }
        b bVar = new b(yVar, this.f17866k, j5, j6);
        this.f17867l = bVar;
        return bVar.b();
    }

    private void l(InterfaceC1162q interfaceC1162q) throws IOException {
        byte[] bArr = this.f17856a;
        interfaceC1162q.o(bArr, 0, bArr.length);
        interfaceC1162q.g();
        this.f17862g = 2;
    }

    private void m() {
        ((O) G.h(this.f17861f)).b((this.f17869n * 1000000) / ((long) ((y) G.h(this.f17864i)).f17173e), 1, this.f17868m, 0, null);
    }

    private int n(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        boolean z4;
        C0574a.e(this.f17861f);
        C0574a.e(this.f17864i);
        b bVar = this.f17867l;
        if (bVar != null && bVar.d()) {
            return this.f17867l.c(interfaceC1162q, i5);
        }
        if (this.f17869n == -1) {
            this.f17869n = p023e1.v.i(interfaceC1162q, this.f17864i);
            return 0;
        }
        int iG = this.f17857b.g();
        if (iG < 32768) {
            int iC = interfaceC1162q.c(this.f17857b.e(), iG, 32768 - iG);
            z4 = iC == -1;
            if (!z4) {
                this.f17857b.T(iG + iC);
            } else if (this.f17857b.a() == 0) {
                m();
                return -1;
            }
        } else {
            z4 = false;
        }
        int iF = this.f17857b.f();
        int i6 = this.f17868m;
        int i7 = this.f17865j;
        if (i6 < i7) {
            v vVar = this.f17857b;
            vVar.V(Math.min(i7 - i6, vVar.a()));
        }
        long jG = g(this.f17857b, z4);
        int iF2 = this.f17857b.f() - iF;
        this.f17857b.U(iF);
        this.f17861f.e(this.f17857b, iF2);
        this.f17868m += iF2;
        if (jG != -1) {
            m();
            this.f17868m = 0;
            this.f17869n = jG;
        }
        if (this.f17857b.a() < 16) {
            int iA = this.f17857b.a();
            System.arraycopy(this.f17857b.e(), this.f17857b.f(), this.f17857b.e(), 0, iA);
            this.f17857b.U(0);
            this.f17857b.T(iA);
        }
        return 0;
    }

    private void o(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f17863h = w.d(interfaceC1162q, !this.f17858c);
        this.f17862g = 1;
    }

    private void p(InterfaceC1162q interfaceC1162q) throws IOException {
        w.a aVar = new w.a(this.f17864i);
        boolean zE = false;
        while (!zE) {
            zE = w.e(interfaceC1162q, aVar);
            this.f17864i = (y) G.h(aVar.f17166a);
        }
        C0574a.e(this.f17864i);
        this.f17865j = Math.max(this.f17864i.f17171c, 6);
        ((O) G.h(this.f17861f)).a(this.f17864i.g(this.f17856a, this.f17863h));
        this.f17862g = 4;
    }

    private void q(InterfaceC1162q interfaceC1162q) throws IOException {
        w.i(interfaceC1162q);
        this.f17862g = 3;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        if (j5 == 0) {
            this.f17862g = 0;
        } else {
            b bVar = this.f17867l;
            if (bVar != null) {
                bVar.h(j6);
            }
        }
        this.f17869n = j6 != 0 ? -1L : 0L;
        this.f17868m = 0;
        this.f17857b.Q(0);
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws Throwable {
        w.c(interfaceC1162q, false);
        return w.a(interfaceC1162q);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        int i6 = this.f17862g;
        if (i6 == 0) {
            o(interfaceC1162q);
            return 0;
        }
        if (i6 == 1) {
            l(interfaceC1162q);
            return 0;
        }
        if (i6 == 2) {
            q(interfaceC1162q);
            return 0;
        }
        if (i6 == 3) {
            p(interfaceC1162q);
            return 0;
        }
        if (i6 == 4) {
            i(interfaceC1162q);
            return 0;
        }
        if (i6 == 5) {
            return n(interfaceC1162q, i5);
        }
        throw new IllegalStateException();
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f17860e = rVar;
        this.f17861f = rVar.s(0, 1);
        rVar.n();
    }

    public d(int i5) {
        this.f17856a = new byte[42];
        this.f17857b = new v(new byte[32768], 0);
        this.f17858c = (i5 & 1) != 0;
        this.f17859d = new e1.v.a();
        this.f17862g = 0;
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
