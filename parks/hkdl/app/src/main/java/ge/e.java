package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class e {
    private static final he.c.a a = he.c.a.a("ef");
    private static final he.c.a b = he.c.a.a("ty", "v");

    private static de.a a(he.c cVar, ud.j jVar) throws IOException {
        cVar.f();
        de.a aVar = null;
        while (true) {
            boolean z = false;
            while (true) {
                if (!cVar.l()) {
                    cVar.k();
                    return aVar;
                }
                int iS = cVar.S(b);
                if (iS != 0) {
                    if (iS != 1) {
                        cVar.T();
                        cVar.V();
                    } else if (z) {
                        aVar = new de.a(d.e(cVar, jVar));
                    } else {
                        cVar.V();
                    }
                } else if (cVar.y() == 0) {
                    z = true;
                }
            }
        }
    }

    static de.a b(he.c cVar, ud.j jVar) throws IOException {
        de.a aVar = null;
        while (cVar.l()) {
            if (cVar.S(a) != 0) {
                cVar.T();
                cVar.V();
            } else {
                cVar.b();
                while (cVar.l()) {
                    de.a aVarA = a(cVar, jVar);
                    if (aVarA != null) {
                        aVar = aVarA;
                    }
                }
                cVar.i();
            }
        }
        return aVar;
    }
}
