package g7;

import b8.s;
import b8.t;
import com.google.common.base.p;
import com.google.common.collect.b2;
import e7.k0;
import e7.m0;
import e7.n0;
import e7.q;
import e7.r;
import e7.u0;
import java.io.IOException;
import java.util.ArrayList;
import x5.w;
import z5.e0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b implements q {
    private final e0 a;
    private final c b;
    private final boolean c;
    private final s.a d;
    private int e;
    private e7.s f;
    private g7.c g;
    private long h;
    private e[] i;
    private long j;
    private e k;
    private int l;
    private long m;
    private long n;
    private int o;
    private boolean p;

    /* JADX INFO: renamed from: g7.b$b, reason: collision with other inner class name */
    private class C0177b implements n0 {
        private final long a;

        public C0177b(long j) {
            this.a = j;
        }

        @Override // e7.n0
        public n0.a c(long j) {
            n0.a aVarI = b.this.i[0].i(j);
            for (int i = 1; i < b.this.i.length; i++) {
                n0.a aVarI2 = b.this.i[i].i(j);
                if (aVarI2.a.b < aVarI.a.b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // e7.n0
        public boolean d() {
            return true;
        }

        @Override // e7.n0
        public long i() {
            return this.a;
        }
    }

    private static class c {
        public int a;
        public int b;
        public int c;

        private c() {
        }

        public void a(e0 e0Var) {
            this.a = e0Var.D();
            this.b = e0Var.D();
            this.c = 0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        public void b(e0 e0Var) throws w {
            a(e0Var);
            if (this.a == 1414744396) {
                this.c = e0Var.D();
                return;
            }
            throw w.a("LIST expected, found: " + this.a, (Throwable) null);
        }
    }

    public b(int i, s.a aVar) {
        this.d = aVar;
        this.c = (i & 1) == 0;
        this.a = new e0(12);
        this.b = new c();
        this.f = new k0();
        this.i = new e[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    private static void h(r rVar) throws IOException {
        if ((rVar.getPosition() & 1) == 1) {
            rVar.o(1);
        }
    }

    private e i(int i) {
        for (e eVar : this.i) {
            if (eVar.j(i)) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void j(e0 e0Var) throws w, IOException {
        f fVarC = f.c(1819436136, e0Var);
        if (fVarC.getType() != 1819436136) {
            throw w.a("Unexpected header list type " + fVarC.getType(), (Throwable) null);
        }
        g7.c cVar = (g7.c) fVarC.b(g7.c.class);
        if (cVar == null) {
            throw w.a("AviHeader not found", (Throwable) null);
        }
        this.g = cVar;
        this.h = ((long) cVar.c) * ((long) cVar.a);
        ArrayList arrayList = new ArrayList();
        b2 b2VarH = fVarC.a.h();
        int i = 0;
        while (b2VarH.hasNext()) {
            g7.a aVar = (g7.a) b2VarH.next();
            if (aVar.getType() == 1819440243) {
                int i2 = i + 1;
                e eVarM = m((f) aVar, i);
                if (eVarM != null) {
                    arrayList.add(eVarM);
                }
                i = i2;
            }
        }
        this.i = (e[]) arrayList.toArray(new e[0]);
        this.f.p();
    }

    private void k(e0 e0Var) {
        int i;
        long jL = l(e0Var);
        while (true) {
            if (e0Var.a() < 16) {
                break;
            }
            int iD = e0Var.D();
            int iD2 = e0Var.D();
            long jD = ((long) e0Var.D()) + jL;
            e0Var.g0(4);
            e eVarI = i(iD);
            if (eVarI != null) {
                eVarI.b(jD, (iD2 & 16) == 16);
            }
        }
        for (e eVar : this.i) {
            eVar.c();
        }
        this.p = true;
        if (this.i.length == 0) {
            this.f.k(new n0.b(this.h));
        } else {
            this.f.k(new C0177b(this.h));
        }
    }

    private long l(e0 e0Var) {
        if (e0Var.a() < 16) {
            return 0L;
        }
        int iG = e0Var.g();
        e0Var.g0(8);
        long jD = e0Var.D();
        long j = this.m;
        long j2 = jD <= j ? j + 8 : 0L;
        e0Var.f0(iG);
        return j2;
    }

    private e m(f fVar, int i) {
        d dVar = (d) fVar.b(d.class);
        g gVar = (g) fVar.b(g.class);
        if (dVar == null) {
            v.h("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (gVar == null) {
            v.h("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jA = dVar.a();
        androidx.media3.common.a aVar = gVar.a;
        androidx.media3.common.a.b bVarB = aVar.b();
        bVarB.i0(i);
        int i2 = dVar.f;
        if (i2 != 0) {
            bVarB.o0(i2);
        }
        h hVar = (h) fVar.b(h.class);
        if (hVar != null) {
            bVarB.l0(hVar.a);
        }
        int iK = x5.v.k(aVar.o);
        if (iK != 1 && iK != 2) {
            return null;
        }
        u0 u0VarD = this.f.d(i, iK);
        u0VarD.g(bVarB.P());
        u0VarD.e(jA);
        this.h = Math.max(this.h, jA);
        return new e(i, dVar, u0VarD);
    }

    private int n(r rVar) throws IOException {
        if (rVar.getPosition() >= this.n) {
            return -1;
        }
        e eVar = this.k;
        if (eVar == null) {
            h(rVar);
            rVar.f(this.a.f(), 0, 12);
            this.a.f0(0);
            int iD = this.a.D();
            if (iD == 1414744396) {
                this.a.f0(8);
                rVar.o(this.a.D() != 1769369453 ? 8 : 12);
                rVar.i();
                return 0;
            }
            int iD2 = this.a.D();
            if (iD == 1263424842) {
                this.j = rVar.getPosition() + ((long) iD2) + 8;
                return 0;
            }
            rVar.o(8);
            rVar.i();
            e eVarI = i(iD);
            if (eVarI == null) {
                this.j = rVar.getPosition() + ((long) iD2);
                return 0;
            }
            eVarI.n(iD2);
            this.k = eVarI;
        } else if (eVar.m(rVar)) {
            this.k = null;
        }
        return 0;
    }

    private boolean o(r rVar, m0 m0Var) throws IOException {
        boolean z;
        if (this.j != -1) {
            long position = rVar.getPosition();
            long j = this.j;
            if (j < position || j > 262144 + position) {
                m0Var.a = j;
                z = true;
            } else {
                rVar.o((int) (j - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        return z;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (e eVar : this.i) {
            eVar.o(j);
        }
        if (j != 0) {
            this.e = 6;
        } else if (this.i.length == 0) {
            this.e = 0;
        } else {
            this.e = 3;
        }
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        this.e = 0;
        if (this.c) {
            sVar = new t(sVar, this.d);
        }
        this.f = sVar;
        this.j = -1L;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws w, IOException {
        if (o(rVar, m0Var)) {
            return 1;
        }
        switch (this.e) {
            case 0:
                if (!f(rVar)) {
                    throw w.a("AVI Header List not found", (Throwable) null);
                }
                rVar.o(12);
                this.e = 1;
                return 0;
            case 1:
                rVar.readFully(this.a.f(), 0, 12);
                this.a.f0(0);
                this.b.b(this.a);
                c cVar = this.b;
                if (cVar.c == 1819436136) {
                    this.l = cVar.b;
                    this.e = 2;
                    return 0;
                }
                throw w.a("hdrl expected, found: " + this.b.c, (Throwable) null);
            case 2:
                int i = this.l - 4;
                e0 e0Var = new e0(i);
                rVar.readFully(e0Var.f(), 0, i);
                j(e0Var);
                this.e = 3;
                return 0;
            case 3:
                if (this.m != -1) {
                    long position = rVar.getPosition();
                    long j = this.m;
                    if (position != j) {
                        this.j = j;
                        return 0;
                    }
                }
                rVar.f(this.a.f(), 0, 12);
                rVar.i();
                this.a.f0(0);
                this.b.a(this.a);
                int iD = this.a.D();
                int i2 = this.b.a;
                if (i2 == 1179011410) {
                    rVar.o(12);
                    return 0;
                }
                if (i2 != 1414744396 || iD != 1769369453) {
                    this.j = rVar.getPosition() + ((long) this.b.b) + 8;
                    return 0;
                }
                long position2 = rVar.getPosition();
                this.m = position2;
                this.n = position2 + ((long) this.b.b) + 8;
                if (!this.p) {
                    if (((g7.c) p.s(this.g)).a()) {
                        this.e = 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.k(new n0.b(this.h));
                    this.p = true;
                }
                this.j = rVar.getPosition() + 12;
                this.e = 6;
                return 0;
            case 4:
                rVar.readFully(this.a.f(), 0, 8);
                this.a.f0(0);
                int iD2 = this.a.D();
                int iD3 = this.a.D();
                if (iD2 == 829973609) {
                    this.e = 5;
                    this.o = iD3;
                } else {
                    this.j = rVar.getPosition() + ((long) iD3);
                }
                return 0;
            case 5:
                e0 e0Var2 = new e0(this.o);
                rVar.readFully(e0Var2.f(), 0, this.o);
                k(e0Var2);
                this.e = 6;
                this.j = this.m;
                return 0;
            case 6:
                return n(rVar);
            default:
                throw new AssertionError();
        }
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        rVar.f(this.a.f(), 0, 12);
        this.a.f0(0);
        if (this.a.D() != 1179011410) {
            return false;
        }
        this.a.g0(4);
        return this.a.D() == 541677121;
    }

    @Override // e7.q
    public void release() {
    }
}
