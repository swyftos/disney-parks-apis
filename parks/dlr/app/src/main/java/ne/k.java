package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class k {
    private static final oe.c.a f = oe.c.a.a("ef");
    private static final oe.c.a g = oe.c.a.a("nm", "v");
    private je.a a;
    private je.b b;
    private je.b c;
    private je.b d;
    private je.b e;

    private void a(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        String strP = "";
        while (cVar.w()) {
            int iY = cVar.Y(g);
            if (iY != 0) {
                if (iY == 1) {
                    strP.getClass();
                    switch (strP) {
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
                            cVar.c0();
                            break;
                    }
                } else {
                    cVar.b0();
                    cVar.c0();
                }
            } else {
                strP = cVar.P();
            }
        }
        cVar.u();
    }

    j b(oe.c cVar, be.j jVar) throws IOException {
        je.b bVar;
        je.b bVar2;
        je.b bVar3;
        je.b bVar4;
        while (cVar.w()) {
            if (cVar.Y(f) != 0) {
                cVar.b0();
                cVar.c0();
            } else {
                cVar.b();
                while (cVar.w()) {
                    a(cVar, jVar);
                }
                cVar.q();
            }
        }
        je.a aVar = this.a;
        if (aVar == null || (bVar = this.b) == null || (bVar2 = this.c) == null || (bVar3 = this.d) == null || (bVar4 = this.e) == null) {
            return null;
        }
        return new j(aVar, bVar, bVar2, bVar3, bVar4);
    }
}
