package l7;

import com.google.common.collect.d3;
import e6.v;
import e6.w;
import g8.s;
import h6.c0;
import h6.t;
import j7.k0;
import j7.m0;
import j7.n0;
import j7.q;
import j7.r;
import j7.u0;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements q {
    private final c0 a;
    private final c b;
    private final boolean c;
    private final s.a d;
    private int e;
    private j7.s f;
    private l7.c g;
    private long h;
    private e[] i;
    private long j;
    private e k;
    private int l;
    private long m;
    private long n;
    private int o;
    private boolean p;

    /* JADX INFO: renamed from: l7.b$b, reason: collision with other inner class name */
    private class C0250b implements n0 {
        private final long a;

        public C0250b(long j) {
            this.a = j;
        }

        @Override // j7.n0
        public long getDurationUs() {
            return this.a;
        }

        @Override // j7.n0
        public n0.a getSeekPoints(long j) {
            n0.a aVarI = b.this.i[0].i(j);
            for (int i = 1; i < b.this.i.length; i++) {
                n0.a aVarI2 = b.this.i[i].i(j);
                if (aVarI2.a.b < aVarI.a.b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // j7.n0
        public boolean isSeekable() {
            return true;
        }
    }

    private static class c {
        public int a;
        public int b;
        public int c;

        private c() {
        }

        public void a(c0 c0Var) {
            this.a = c0Var.D();
            this.b = c0Var.D();
            this.c = 0;
        }

        public void b(c0 c0Var) throws w {
            a(c0Var);
            if (this.a == 1414744396) {
                this.c = c0Var.D();
                return;
            }
            throw w.a("LIST expected, found: " + this.a, null);
        }
    }

    public b(int i, s.a aVar) {
        this.d = aVar;
        this.c = (i & 1) == 0;
        this.a = new c0(12);
        this.b = new c();
        this.f = new k0();
        this.i = new e[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    private static void g(r rVar) throws IOException {
        if ((rVar.getPosition() & 1) == 1) {
            rVar.skipFully(1);
        }
    }

    private e h(int i) {
        for (e eVar : this.i) {
            if (eVar.j(i)) {
                return eVar;
            }
        }
        return null;
    }

    private void i(c0 c0Var) throws IOException {
        f fVarC = f.c(1819436136, c0Var);
        if (fVarC.getType() != 1819436136) {
            throw w.a("Unexpected header list type " + fVarC.getType(), null);
        }
        l7.c cVar = (l7.c) fVarC.b(l7.c.class);
        if (cVar == null) {
            throw w.a("AviHeader not found", null);
        }
        this.g = cVar;
        this.h = ((long) cVar.c) * ((long) cVar.a);
        ArrayList arrayList = new ArrayList();
        d3 d3VarJ = fVarC.a.j();
        int i = 0;
        while (d3VarJ.hasNext()) {
            l7.a aVar = (l7.a) d3VarJ.next();
            if (aVar.getType() == 1819440243) {
                int i2 = i + 1;
                e eVarL = l((f) aVar, i);
                if (eVarL != null) {
                    arrayList.add(eVarL);
                }
                i = i2;
            }
        }
        this.i = (e[]) arrayList.toArray(new e[0]);
        this.f.endTracks();
    }

    private void j(c0 c0Var) {
        int i;
        long jK = k(c0Var);
        while (true) {
            if (c0Var.a() < 16) {
                break;
            }
            int iD = c0Var.D();
            int iD2 = c0Var.D();
            long jD = ((long) c0Var.D()) + jK;
            c0Var.g0(4);
            e eVarH = h(iD);
            if (eVarH != null) {
                eVarH.b(jD, (iD2 & 16) == 16);
            }
        }
        for (e eVar : this.i) {
            eVar.c();
        }
        this.p = true;
        if (this.i.length == 0) {
            this.f.e(new n0.b(this.h));
        } else {
            this.f.e(new C0250b(this.h));
        }
    }

    private long k(c0 c0Var) {
        if (c0Var.a() < 16) {
            return 0L;
        }
        int iG = c0Var.g();
        c0Var.g0(8);
        long jD = c0Var.D();
        long j = this.m;
        long j2 = jD <= j ? j + 8 : 0L;
        c0Var.f0(iG);
        return j2;
    }

    private e l(f fVar, int i) {
        d dVar = (d) fVar.b(d.class);
        g gVar = (g) fVar.b(g.class);
        if (dVar == null) {
            t.h("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (gVar == null) {
            t.h("AviExtractor", "Missing Stream Format");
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
        int iK = v.k(aVar.o);
        if (iK != 1 && iK != 2) {
            return null;
        }
        u0 u0VarTrack = this.f.track(i, iK);
        u0VarTrack.d(bVarB.P());
        u0VarTrack.b(jA);
        this.h = Math.max(this.h, jA);
        return new e(i, dVar, u0VarTrack);
    }

    private int m(r rVar) throws IOException {
        if (rVar.getPosition() >= this.n) {
            return -1;
        }
        e eVar = this.k;
        if (eVar == null) {
            g(rVar);
            rVar.peekFully(this.a.f(), 0, 12);
            this.a.f0(0);
            int iD = this.a.D();
            if (iD == 1414744396) {
                this.a.f0(8);
                rVar.skipFully(this.a.D() != 1769369453 ? 8 : 12);
                rVar.resetPeekPosition();
                return 0;
            }
            int iD2 = this.a.D();
            if (iD == 1263424842) {
                this.j = rVar.getPosition() + ((long) iD2) + 8;
                return 0;
            }
            rVar.skipFully(8);
            rVar.resetPeekPosition();
            e eVarH = h(iD);
            if (eVarH == null) {
                this.j = rVar.getPosition() + ((long) iD2);
                return 0;
            }
            eVarH.n(iD2);
            this.k = eVarH;
        } else if (eVar.m(rVar)) {
            this.k = null;
        }
        return 0;
    }

    private boolean n(r rVar, m0 m0Var) throws IOException {
        boolean z;
        if (this.j != -1) {
            long position = rVar.getPosition();
            long j = this.j;
            if (j < position || j > 262144 + position) {
                m0Var.a = j;
                z = true;
            } else {
                rVar.skipFully((int) (j - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        return z;
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        this.e = 0;
        if (this.c) {
            sVar = new g8.t(sVar, this.d);
        }
        this.f = sVar;
        this.j = -1L;
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        if (n(rVar, m0Var)) {
            return 1;
        }
        switch (this.e) {
            case 0:
                if (!f(rVar)) {
                    throw w.a("AVI Header List not found", null);
                }
                rVar.skipFully(12);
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
                throw w.a("hdrl expected, found: " + this.b.c, null);
            case 2:
                int i = this.l - 4;
                c0 c0Var = new c0(i);
                rVar.readFully(c0Var.f(), 0, i);
                i(c0Var);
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
                rVar.peekFully(this.a.f(), 0, 12);
                rVar.resetPeekPosition();
                this.a.f0(0);
                this.b.a(this.a);
                int iD = this.a.D();
                int i2 = this.b.a;
                if (i2 == 1179011410) {
                    rVar.skipFully(12);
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
                    if (((l7.c) com.google.common.base.s.s(this.g)).a()) {
                        this.e = 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.e(new n0.b(this.h));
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
                c0 c0Var2 = new c0(this.o);
                rVar.readFully(c0Var2.f(), 0, this.o);
                j(c0Var2);
                this.e = 6;
                this.j = this.m;
                return 0;
            case 6:
                return m(rVar);
            default:
                throw new AssertionError();
        }
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        rVar.peekFully(this.a.f(), 0, 12);
        this.a.f0(0);
        if (this.a.D() != 1179011410) {
            return false;
        }
        this.a.g0(4);
        return this.a.D() == 541677121;
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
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
}
