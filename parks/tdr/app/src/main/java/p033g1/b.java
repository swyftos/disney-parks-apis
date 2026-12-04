package p033g1;

import B1.r;
import B1.t;
import K0.y;
import N0.C0574a;
import N0.m;
import N0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import p023e1.G;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.O;
import p123z0.e;
import v5.Y;

/* JADX INFO: compiled from: AviExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements InterfaceC1161p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f17343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f17344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f17345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r.a f17346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p023e1.r f17348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p033g1.c f17349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f17350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e[] f17351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f17352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f17353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f17355m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f17356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f17358p;

    /* JADX INFO: renamed from: g1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AviExtractor.java */
    private class C0177b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f17359a;

        public C0177b(long j5) {
            this.f17359a = j5;
        }

        @Override // p023e1.J
        public J.a d(long j5) {
            J.a aVarI = b.this.f17351i[0].i(j5);
            for (int i5 = 1; i5 < b.this.f17351i.length; i5++) {
                J.a aVarI2 = b.this.f17351i[i5].i(j5);
                if (aVarI2.f16995a.f17001b < aVarI.f16995a.f17001b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // p023e1.J
        public boolean i() {
            return true;
        }

        @Override // p023e1.J
        public long m() {
            return this.f17359a;
        }
    }

    /* JADX INFO: compiled from: AviExtractor.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17363c;

        private c() {
        }

        public void a(v vVar) {
            this.f17361a = vVar.u();
            this.f17362b = vVar.u();
            this.f17363c = 0;
        }

        public void b(v vVar) throws ParserException {
            a(vVar);
            if (this.f17361a == 1414744396) {
                this.f17363c = vVar.u();
                return;
            }
            throw ParserException.a("LIST expected, found: " + this.f17361a, null);
        }
    }

    public b(int i5, r.a aVar) {
        this.f17346d = aVar;
        this.f17345c = (i5 & 1) == 0;
        this.f17343a = new v(12);
        this.f17344b = new c();
        this.f17348f = new G();
        this.f17351i = new e[0];
        this.f17355m = -1L;
        this.f17356n = -1L;
        this.f17354l = -1;
        this.f17350h = -9223372036854775807L;
    }

    private static void g(InterfaceC1162q interfaceC1162q) throws IOException {
        if ((interfaceC1162q.getPosition() & 1) == 1) {
            interfaceC1162q.m(1);
        }
    }

    private e i(int i5) {
        for (e eVar : this.f17351i) {
            if (eVar.j(i5)) {
                return eVar;
            }
        }
        return null;
    }

    private void j(v vVar) throws IOException {
        f fVarC = f.c(1819436136, vVar);
        if (fVarC.getType() != 1819436136) {
            throw ParserException.a("Unexpected header list type " + fVarC.getType(), null);
        }
        p033g1.c cVar = (p033g1.c) fVarC.b(p033g1.c.class);
        if (cVar == null) {
            throw ParserException.a("AviHeader not found", null);
        }
        this.f17349g = cVar;
        this.f17350h = ((long) cVar.f17366c) * ((long) cVar.f17364a);
        ArrayList arrayList = new ArrayList();
        Y yK = fVarC.f17386a.k();
        int i5 = 0;
        while (yK.hasNext()) {
            p033g1.a aVar = (p033g1.a) yK.next();
            if (aVar.getType() == 1819440243) {
                int i6 = i5 + 1;
                e eVarN = n((f) aVar, i5);
                if (eVarN != null) {
                    arrayList.add(eVarN);
                }
                i5 = i6;
            }
        }
        this.f17351i = (e[]) arrayList.toArray(new e[0]);
        this.f17348f.n();
    }

    private void l(v vVar) {
        long jM = m(vVar);
        while (vVar.a() >= 16) {
            int iU = vVar.u();
            int iU2 = vVar.u();
            long jU = ((long) vVar.u()) + jM;
            vVar.u();
            e eVarI = i(iU);
            if (eVarI != null) {
                if ((iU2 & 16) == 16) {
                    eVarI.b(jU);
                }
                eVarI.k();
            }
        }
        for (e eVar : this.f17351i) {
            eVar.c();
        }
        this.f17358p = true;
        this.f17348f.q(new C0177b(this.f17350h));
    }

    private long m(v vVar) {
        if (vVar.a() < 16) {
            return 0L;
        }
        int iF = vVar.f();
        vVar.V(8);
        long jU = vVar.u();
        long j5 = this.f17355m;
        long j6 = jU <= j5 ? j5 + 8 : 0L;
        vVar.U(iF);
        return j6;
    }

    private e n(f fVar, int i5) {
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
        K0.r rVar = gVar.f17388a;
        K0.r.b bVarA = rVar.a();
        bVarA.Z(i5);
        int i6 = dVar.f17373f;
        if (i6 != 0) {
            bVarA.f0(i6);
        }
        h hVar = (h) fVar.b(h.class);
        if (hVar != null) {
            bVarA.c0(hVar.f17389a);
        }
        int i7 = y.i(rVar.f1908n);
        if (i7 != 1 && i7 != 2) {
            return null;
        }
        O oS = this.f17348f.s(i5, i7);
        oS.a(bVarA.K());
        e eVar = new e(i5, i7, jA, dVar.f17372e, oS);
        this.f17350h = jA;
        return eVar;
    }

    private int o(InterfaceC1162q interfaceC1162q) throws IOException {
        if (interfaceC1162q.getPosition() >= this.f17356n) {
            return -1;
        }
        e eVar = this.f17353k;
        if (eVar == null) {
            g(interfaceC1162q);
            interfaceC1162q.o(this.f17343a.e(), 0, 12);
            this.f17343a.U(0);
            int iU = this.f17343a.u();
            if (iU == 1414744396) {
                this.f17343a.U(8);
                interfaceC1162q.m(this.f17343a.u() != 1769369453 ? 8 : 12);
                interfaceC1162q.g();
                return 0;
            }
            int iU2 = this.f17343a.u();
            if (iU == 1263424842) {
                this.f17352j = interfaceC1162q.getPosition() + ((long) iU2) + 8;
                return 0;
            }
            interfaceC1162q.m(8);
            interfaceC1162q.g();
            e eVarI = i(iU);
            if (eVarI == null) {
                this.f17352j = interfaceC1162q.getPosition() + ((long) iU2);
                return 0;
            }
            eVarI.n(iU2);
            this.f17353k = eVarI;
        } else if (eVar.m(interfaceC1162q)) {
            this.f17353k = null;
        }
        return 0;
    }

    private boolean p(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        boolean z4;
        if (this.f17352j != -1) {
            long position = interfaceC1162q.getPosition();
            long j5 = this.f17352j;
            if (j5 < position || j5 > 262144 + position) {
                i5.f16994a = j5;
                z4 = true;
            } else {
                interfaceC1162q.m((int) (j5 - position));
                z4 = false;
            }
        } else {
            z4 = false;
        }
        this.f17352j = -1L;
        return z4;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f17352j = -1L;
        this.f17353k = null;
        for (e eVar : this.f17351i) {
            eVar.o(j5);
        }
        if (j5 != 0) {
            this.f17347e = 6;
        } else if (this.f17351i.length == 0) {
            this.f17347e = 0;
        } else {
            this.f17347e = 3;
        }
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.o(this.f17343a.e(), 0, 12);
        this.f17343a.U(0);
        if (this.f17343a.u() != 1179011410) {
            return false;
        }
        this.f17343a.V(4);
        return this.f17343a.u() == 541677121;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        if (p(interfaceC1162q, i5)) {
            return 1;
        }
        switch (this.f17347e) {
            case 0:
                if (!c(interfaceC1162q)) {
                    throw ParserException.a("AVI Header List not found", null);
                }
                interfaceC1162q.m(12);
                this.f17347e = 1;
                return 0;
            case 1:
                interfaceC1162q.readFully(this.f17343a.e(), 0, 12);
                this.f17343a.U(0);
                this.f17344b.b(this.f17343a);
                c cVar = this.f17344b;
                if (cVar.f17363c == 1819436136) {
                    this.f17354l = cVar.f17362b;
                    this.f17347e = 2;
                    return 0;
                }
                throw ParserException.a("hdrl expected, found: " + this.f17344b.f17363c, null);
            case 2:
                int i6 = this.f17354l - 4;
                v vVar = new v(i6);
                interfaceC1162q.readFully(vVar.e(), 0, i6);
                j(vVar);
                this.f17347e = 3;
                return 0;
            case 3:
                if (this.f17355m != -1) {
                    long position = interfaceC1162q.getPosition();
                    long j5 = this.f17355m;
                    if (position != j5) {
                        this.f17352j = j5;
                        return 0;
                    }
                }
                interfaceC1162q.o(this.f17343a.e(), 0, 12);
                interfaceC1162q.g();
                this.f17343a.U(0);
                this.f17344b.a(this.f17343a);
                int iU = this.f17343a.u();
                int i7 = this.f17344b.f17361a;
                if (i7 == 1179011410) {
                    interfaceC1162q.m(12);
                    return 0;
                }
                if (i7 != 1414744396 || iU != 1769369453) {
                    this.f17352j = interfaceC1162q.getPosition() + ((long) this.f17344b.f17362b) + 8;
                    return 0;
                }
                long position2 = interfaceC1162q.getPosition();
                this.f17355m = position2;
                this.f17356n = position2 + ((long) this.f17344b.f17362b) + 8;
                if (!this.f17358p) {
                    if (((p033g1.c) C0574a.e(this.f17349g)).a()) {
                        this.f17347e = 4;
                        this.f17352j = this.f17356n;
                        return 0;
                    }
                    this.f17348f.q(new J.b(this.f17350h));
                    this.f17358p = true;
                }
                this.f17352j = interfaceC1162q.getPosition() + 12;
                this.f17347e = 6;
                return 0;
            case 4:
                interfaceC1162q.readFully(this.f17343a.e(), 0, 8);
                this.f17343a.U(0);
                int iU2 = this.f17343a.u();
                int iU3 = this.f17343a.u();
                if (iU2 == 829973609) {
                    this.f17347e = 5;
                    this.f17357o = iU3;
                } else {
                    this.f17352j = interfaceC1162q.getPosition() + ((long) iU3);
                }
                return 0;
            case 5:
                v vVar2 = new v(this.f17357o);
                interfaceC1162q.readFully(vVar2.e(), 0, this.f17357o);
                l(vVar2);
                this.f17347e = 6;
                this.f17352j = this.f17355m;
                return 0;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return o(interfaceC1162q);
            default:
                throw new AssertionError();
        }
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        this.f17347e = 0;
        if (this.f17345c) {
            rVar = new t(rVar, this.f17346d);
        }
        this.f17348f = rVar;
        this.f17352j = -1L;
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
