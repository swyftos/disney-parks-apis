package ne;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class d {
    private static <T> List<qe.a<T>> a(oe.c cVar, float f, be.j jVar, n0<T> n0Var) throws IOException {
        return u.a(cVar, jVar, f, n0Var, false);
    }

    private static <T> List<qe.a<T>> b(oe.c cVar, be.j jVar, n0<T> n0Var) throws IOException {
        return u.a(cVar, jVar, 1.0f, n0Var, false);
    }

    static je.a c(oe.c cVar, be.j jVar) throws IOException {
        return new je.a(b(cVar, jVar, g.a));
    }

    static je.j d(oe.c cVar, be.j jVar) throws IOException {
        return new je.j(a(cVar, pe.l.e(), jVar, i.a));
    }

    public static je.b e(oe.c cVar, be.j jVar) throws IOException {
        return f(cVar, jVar, true);
    }

    public static je.b f(oe.c cVar, be.j jVar, boolean z) throws IOException {
        return new je.b(a(cVar, z ? pe.l.e() : 1.0f, jVar, l.a));
    }

    static je.c g(oe.c cVar, be.j jVar, int i) throws IOException {
        return new je.c(b(cVar, jVar, new o(i)));
    }

    static je.d h(oe.c cVar, be.j jVar) throws IOException {
        return new je.d(b(cVar, jVar, r.a));
    }

    static je.f i(oe.c cVar, be.j jVar) throws IOException {
        return new je.f(u.a(cVar, jVar, pe.l.e(), b0.a, true));
    }

    static je.g j(oe.c cVar, be.j jVar) throws IOException {
        return new je.g(b(cVar, jVar, g0.a));
    }

    static je.h k(oe.c cVar, be.j jVar) throws IOException {
        return new je.h(a(cVar, pe.l.e(), jVar, h0.a));
    }
}
