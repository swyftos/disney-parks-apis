package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class e {
    private static final oe.c.a a = oe.c.a.a("ef");
    private static final oe.c.a b = oe.c.a.a("ty", "v");

    private static ke.a a(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        ke.a aVar = null;
        while (true) {
            boolean z = false;
            while (true) {
                if (!cVar.F()) {
                    cVar.E();
                    return aVar;
                }
                int iD0 = cVar.d0(b);
                if (iD0 != 0) {
                    if (iD0 != 1) {
                        cVar.i0();
                        cVar.j0();
                    } else if (z) {
                        aVar = new ke.a(d.e(cVar, jVar));
                    } else {
                        cVar.j0();
                    }
                } else if (cVar.M() == 0) {
                    z = true;
                }
            }
        }
    }

    static ke.a b(oe.c cVar, be.j jVar) throws IOException {
        ke.a aVar = null;
        while (cVar.F()) {
            if (cVar.d0(a) != 0) {
                cVar.i0();
                cVar.j0();
            } else {
                cVar.b();
                while (cVar.F()) {
                    ke.a aVarA = a(cVar, jVar);
                    if (aVarA != null) {
                        aVar = aVarA;
                    }
                }
                cVar.q();
            }
        }
        return aVar;
    }
}
