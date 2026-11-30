package ge;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class d {
    private static <T> List<je.a<T>> a(he.c cVar, float f, ud.j jVar, n0<T> n0Var) throws IOException {
        return u.a(cVar, jVar, f, n0Var, false);
    }

    private static <T> List<je.a<T>> b(he.c cVar, ud.j jVar, n0<T> n0Var) throws IOException {
        return u.a(cVar, jVar, 1.0f, n0Var, false);
    }

    static ce.a c(he.c cVar, ud.j jVar) throws IOException {
        return new ce.a(b(cVar, jVar, g.a));
    }

    static ce.j d(he.c cVar, ud.j jVar) throws IOException {
        return new ce.j(a(cVar, ie.l.e(), jVar, i.a));
    }

    public static ce.b e(he.c cVar, ud.j jVar) throws IOException {
        return f(cVar, jVar, true);
    }

    public static ce.b f(he.c cVar, ud.j jVar, boolean z) throws IOException {
        return new ce.b(a(cVar, z ? ie.l.e() : 1.0f, jVar, l.a));
    }

    static ce.c g(he.c cVar, ud.j jVar, int i) throws IOException {
        return new ce.c(b(cVar, jVar, new o(i)));
    }

    static ce.d h(he.c cVar, ud.j jVar) throws IOException {
        return new ce.d(b(cVar, jVar, r.a));
    }

    static ce.f i(he.c cVar, ud.j jVar) throws IOException {
        return new ce.f(u.a(cVar, jVar, ie.l.e(), b0.a, true));
    }

    static ce.g j(he.c cVar, ud.j jVar) throws IOException {
        return new ce.g(b(cVar, jVar, g0.a));
    }

    static ce.h k(he.c cVar, ud.j jVar) throws IOException {
        return new ce.h(a(cVar, ie.l.e(), jVar, h0.a));
    }
}
