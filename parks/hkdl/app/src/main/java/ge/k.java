package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class k {
    private static final he.c.a f = he.c.a.a("ef");
    private static final he.c.a g = he.c.a.a("nm", "v");
    private ce.a a;
    private ce.b b;
    private ce.b c;
    private ce.b d;
    private ce.b e;

    private void a(he.c cVar, ud.j jVar) throws IOException {
        cVar.f();
        String strB = "";
        while (cVar.l()) {
            int iS = cVar.S(g);
            if (iS != 0) {
                if (iS == 1) {
                    strB.getClass();
                    switch (strB) {
                        case "Distance":
                            this.d = d.e(cVar, jVar);
                            break;
                        case "Opacity":
                            this.b = d.f(cVar, jVar, false);
                            break;
                        case "Direction":
                            this.c = d.f(cVar, jVar, false);
                            break;
                        case "Shadow Color":
                            this.a = d.c(cVar, jVar);
                            break;
                        case "Softness":
                            this.e = d.e(cVar, jVar);
                            break;
                        default:
                            cVar.V();
                            break;
                    }
                } else {
                    cVar.T();
                    cVar.V();
                }
            } else {
                strB = cVar.B();
            }
        }
        cVar.k();
    }

    j b(he.c cVar, ud.j jVar) throws IOException {
        ce.b bVar;
        ce.b bVar2;
        ce.b bVar3;
        ce.b bVar4;
        while (cVar.l()) {
            if (cVar.S(f) != 0) {
                cVar.T();
                cVar.V();
            } else {
                cVar.b();
                while (cVar.l()) {
                    a(cVar, jVar);
                }
                cVar.i();
            }
        }
        ce.a aVar = this.a;
        if (aVar == null || (bVar = this.b) == null || (bVar2 = this.c) == null || (bVar3 = this.d) == null || (bVar4 = this.e) == null) {
            return null;
        }
        return new j(aVar, bVar, bVar2, bVar3, bVar4);
    }
}
