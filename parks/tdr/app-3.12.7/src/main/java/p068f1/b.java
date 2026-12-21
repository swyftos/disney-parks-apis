package p068f1;

import A1.r;
import A1.t;
import J0.y;
import M0.C1466a;
import M0.m;
import M0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import p042d1.G;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.O;
import p267u5.Y;
import p314y0.e;

/* JADX INFO: compiled from: AviExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements InterfaceC3281p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f33225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f33226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r.a f33228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f33229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p042d1.r f33230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p068f1.c f33231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e[] f33233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f33234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f33235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f33236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f33237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f33238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f33239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f33240p;

    /* JADX INFO: renamed from: f1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AviExtractor.java */
    private class C0330b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f33241a;

        public C0330b(long j10) {
            this.f33241a = j10;
        }

        @Override // p042d1.J
        public J.a d(long j10) {
            J.a aVarI = b.this.f33233i[0].i(j10);
            for (int i10 = 1; i10 < b.this.f33233i.length; i10++) {
                J.a aVarI2 = b.this.f33233i[i10].i(j10);
                if (aVarI2.f32502a.f32508b < aVarI.f32502a.f32508b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // p042d1.J
        public boolean g() {
            return true;
        }

        @Override // p042d1.J
        public long m() {
            return this.f33241a;
        }
    }

    /* JADX INFO: compiled from: AviExtractor.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33245c;

        private c() {
        }

        public void a(v vVar) {
            this.f33243a = vVar.u();
            this.f33244b = vVar.u();
            this.f33245c = 0;
        }

        public void b(v vVar) throws ParserException {
            a(vVar);
            if (this.f33243a == 1414744396) {
                this.f33245c = vVar.u();
                return;
            }
            throw ParserException.a("LIST expected, found: " + this.f33243a, null);
        }
    }

    public b(int i10, r.a aVar) {
        this.f33228d = aVar;
        this.f33227c = (i10 & 1) == 0;
        this.f33225a = new v(12);
        this.f33226b = new c();
        this.f33230f = new G();
        this.f33233i = new e[0];
        this.f33237m = -1L;
        this.f33238n = -1L;
        this.f33236l = -1;
        this.f33232h = -9223372036854775807L;
    }

    private static void f(InterfaceC3282q interfaceC3282q) throws IOException {
        if ((interfaceC3282q.getPosition() & 1) == 1) {
            interfaceC3282q.m(1);
        }
    }

    private e g(int i10) {
        for (e eVar : this.f33233i) {
            if (eVar.j(i10)) {
                return eVar;
            }
        }
        return null;
    }

    private void h(v vVar) throws IOException {
        f fVarC = f.c(1819436136, vVar);
        if (fVarC.getType() != 1819436136) {
            throw ParserException.a("Unexpected header list type " + fVarC.getType(), null);
        }
        p068f1.c cVar = (p068f1.c) fVarC.b(p068f1.c.class);
        if (cVar == null) {
            throw ParserException.a("AviHeader not found", null);
        }
        this.f33231g = cVar;
        this.f33232h = ((long) cVar.f33248c) * ((long) cVar.f33246a);
        ArrayList arrayList = new ArrayList();
        Y<p068f1.a> it = fVarC.f33268a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            p068f1.a next = it.next();
            if (next.getType() == 1819440243) {
                int i11 = i10 + 1;
                e eVarN = n((f) next, i10);
                if (eVarN != null) {
                    arrayList.add(eVarN);
                }
                i10 = i11;
            }
        }
        this.f33233i = (e[]) arrayList.toArray(new e[0]);
        this.f33230f.n();
    }

    private void l(v vVar) {
        long jM = m(vVar);
        while (vVar.a() >= 16) {
            int iU = vVar.u();
            int iU2 = vVar.u();
            long jU = ((long) vVar.u()) + jM;
            vVar.u();
            e eVarG = g(iU);
            if (eVarG != null) {
                if ((iU2 & 16) == 16) {
                    eVarG.b(jU);
                }
                eVarG.k();
            }
        }
        for (e eVar : this.f33233i) {
            eVar.c();
        }
        this.f33240p = true;
        this.f33230f.k(new C0330b(this.f33232h));
    }

    private long m(v vVar) {
        if (vVar.a() < 16) {
            return 0L;
        }
        int iF = vVar.f();
        vVar.V(8);
        long jU = vVar.u();
        long j10 = this.f33237m;
        long j11 = jU <= j10 ? j10 + 8 : 0L;
        vVar.U(iF);
        return j11;
    }

    private e n(f fVar, int i10) {
        d dVar = (d) fVar.b(d.class);
        g gVar = (g) fVar.b(g.class);
        if (dVar == null) {
            m.h("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (gVar == null) {
            m.h("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jA = dVar.a();
        J0.r rVar = gVar.f33270a;
        J0.r.b bVarA = rVar.a();
        bVarA.Z(i10);
        int i11 = dVar.f33255f;
        if (i11 != 0) {
            bVarA.f0(i11);
        }
        h hVar = (h) fVar.b(h.class);
        if (hVar != null) {
            bVarA.c0(hVar.f33271a);
        }
        int i12 = y.i(rVar.f3463n);
        if (i12 != 1 && i12 != 2) {
            return null;
        }
        O oS = this.f33230f.s(i10, i12);
        oS.f(bVarA.K());
        e eVar = new e(i10, i12, jA, dVar.f33254e, oS);
        this.f33232h = jA;
        return eVar;
    }

    private int o(InterfaceC3282q interfaceC3282q) throws IOException {
        if (interfaceC3282q.getPosition() >= this.f33238n) {
            return -1;
        }
        e eVar = this.f33235k;
        if (eVar == null) {
            f(interfaceC3282q);
            interfaceC3282q.o(this.f33225a.e(), 0, 12);
            this.f33225a.U(0);
            int iU = this.f33225a.u();
            if (iU == 1414744396) {
                this.f33225a.U(8);
                interfaceC3282q.m(this.f33225a.u() != 1769369453 ? 8 : 12);
                interfaceC3282q.f();
                return 0;
            }
            int iU2 = this.f33225a.u();
            if (iU == 1263424842) {
                this.f33234j = interfaceC3282q.getPosition() + ((long) iU2) + 8;
                return 0;
            }
            interfaceC3282q.m(8);
            interfaceC3282q.f();
            e eVarG = g(iU);
            if (eVarG == null) {
                this.f33234j = interfaceC3282q.getPosition() + ((long) iU2);
                return 0;
            }
            eVarG.n(iU2);
            this.f33235k = eVarG;
        } else if (eVar.m(interfaceC3282q)) {
            this.f33235k = null;
        }
        return 0;
    }

    private boolean p(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        boolean z10;
        if (this.f33234j != -1) {
            long position = interfaceC3282q.getPosition();
            long j10 = this.f33234j;
            if (j10 < position || j10 > 262144 + position) {
                i10.f32501a = j10;
                z10 = true;
            } else {
                interfaceC3282q.m((int) (j10 - position));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f33234j = -1L;
        return z10;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f33234j = -1L;
        this.f33235k = null;
        for (e eVar : this.f33233i) {
            eVar.o(j10);
        }
        if (j10 != 0) {
            this.f33229e = 6;
        } else if (this.f33233i.length == 0) {
            this.f33229e = 0;
        } else {
            this.f33229e = 3;
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void c(p042d1.r rVar) {
        this.f33229e = 0;
        if (this.f33227c) {
            rVar = new t(rVar, this.f33228d);
        }
        this.f33230f = rVar;
        this.f33234j = -1L;
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        if (p(interfaceC3282q, i10)) {
            return 1;
        }
        switch (this.f33229e) {
            case 0:
                if (!k(interfaceC3282q)) {
                    throw ParserException.a("AVI Header List not found", null);
                }
                interfaceC3282q.m(12);
                this.f33229e = 1;
                return 0;
            case 1:
                interfaceC3282q.readFully(this.f33225a.e(), 0, 12);
                this.f33225a.U(0);
                this.f33226b.b(this.f33225a);
                c cVar = this.f33226b;
                if (cVar.f33245c == 1819436136) {
                    this.f33236l = cVar.f33244b;
                    this.f33229e = 2;
                    return 0;
                }
                throw ParserException.a("hdrl expected, found: " + this.f33226b.f33245c, null);
            case 2:
                int i11 = this.f33236l - 4;
                v vVar = new v(i11);
                interfaceC3282q.readFully(vVar.e(), 0, i11);
                h(vVar);
                this.f33229e = 3;
                return 0;
            case 3:
                if (this.f33237m != -1) {
                    long position = interfaceC3282q.getPosition();
                    long j10 = this.f33237m;
                    if (position != j10) {
                        this.f33234j = j10;
                        return 0;
                    }
                }
                interfaceC3282q.o(this.f33225a.e(), 0, 12);
                interfaceC3282q.f();
                this.f33225a.U(0);
                this.f33226b.a(this.f33225a);
                int iU = this.f33225a.u();
                int i12 = this.f33226b.f33243a;
                if (i12 == 1179011410) {
                    interfaceC3282q.m(12);
                    return 0;
                }
                if (i12 != 1414744396 || iU != 1769369453) {
                    this.f33234j = interfaceC3282q.getPosition() + ((long) this.f33226b.f33244b) + 8;
                    return 0;
                }
                long position2 = interfaceC3282q.getPosition();
                this.f33237m = position2;
                this.f33238n = position2 + ((long) this.f33226b.f33244b) + 8;
                if (!this.f33240p) {
                    if (((p068f1.c) C1466a.e(this.f33231g)).a()) {
                        this.f33229e = 4;
                        this.f33234j = this.f33238n;
                        return 0;
                    }
                    this.f33230f.k(new J.b(this.f33232h));
                    this.f33240p = true;
                }
                this.f33234j = interfaceC3282q.getPosition() + 12;
                this.f33229e = 6;
                return 0;
            case 4:
                interfaceC3282q.readFully(this.f33225a.e(), 0, 8);
                this.f33225a.U(0);
                int iU2 = this.f33225a.u();
                int iU3 = this.f33225a.u();
                if (iU2 == 829973609) {
                    this.f33229e = 5;
                    this.f33239o = iU3;
                } else {
                    this.f33234j = interfaceC3282q.getPosition() + ((long) iU3);
                }
                return 0;
            case 5:
                v vVar2 = new v(this.f33239o);
                interfaceC3282q.readFully(vVar2.e(), 0, this.f33239o);
                l(vVar2);
                this.f33229e = 6;
                this.f33234j = this.f33237m;
                return 0;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return o(interfaceC3282q);
            default:
                throw new AssertionError();
        }
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.o(this.f33225a.e(), 0, 12);
        this.f33225a.U(0);
        if (this.f33225a.u() != 1179011410) {
            return false;
        }
        this.f33225a.V(4);
        return this.f33225a.u() == 541677121;
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
