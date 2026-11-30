package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class e {
    private static final oe.c.a a = oe.c.a.a("ef");
    private static final oe.c.a b = oe.c.a.a("ty", "v");

    private static ke.a a(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        ke.a aVar = null;
        while (true) {
            boolean z = false;
            while (true) {
                if (!cVar.w()) {
                    cVar.u();
                    return aVar;
                }
                int iY = cVar.Y(b);
                if (iY != 0) {
                    if (iY != 1) {
                        cVar.b0();
                        cVar.c0();
                    } else if (z) {
                        aVar = new ke.a(d.e(cVar, jVar));
                    } else {
                        cVar.c0();
                    }
                } else if (cVar.K() == 0) {
                    z = true;
                }
            }
        }
    }

    static ke.a b(oe.c cVar, be.j jVar) throws IOException {
        ke.a aVar = null;
        while (cVar.w()) {
            if (cVar.Y(a) != 0) {
                cVar.b0();
                cVar.c0();
            } else {
                cVar.b();
                while (cVar.w()) {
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
