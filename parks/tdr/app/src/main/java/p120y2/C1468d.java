package p120y2;

import A2.h;
import B2.a;
import java.io.IOException;
import java.util.List;
import p072o2.d;
import p101u2.b;
import p101u2.f;
import p101u2.g;
import p101u2.j;
import p125z2.c;

/* JADX INFO: renamed from: y2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatableValueParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1468d {
    private static <T> List<a<T>> a(c cVar, float f5, d dVar, J<T> j5) throws IOException {
        return r.a(cVar, dVar, f5, j5, false);
    }

    private static <T> List<a<T>> b(c cVar, d dVar, J<T> j5) throws IOException {
        return r.a(cVar, dVar, 1.0f, j5, false);
    }

    static p101u2.a c(c cVar, d dVar) throws IOException {
        return new p101u2.a(b(cVar, dVar, C1470f.f21694a));
    }

    static j d(c cVar, d dVar) throws IOException {
        return new j(b(cVar, dVar, C1472h.f21696a));
    }

    public static b e(c cVar, d dVar) throws IOException {
        return f(cVar, dVar, true);
    }

    public static b f(c cVar, d dVar, boolean z4) throws IOException {
        return new b(a(cVar, z4 ? h.e() : 1.0f, dVar, C1473i.f21698a));
    }

    static p101u2.c g(c cVar, d dVar, int i5) throws IOException {
        return new p101u2.c(b(cVar, dVar, new l(i5)));
    }

    static p101u2.d h(c cVar, d dVar) throws IOException {
        return new p101u2.d(b(cVar, dVar, o.f21708a));
    }

    static f i(c cVar, d dVar) throws IOException {
        return new f(r.a(cVar, dVar, h.e(), y.f21726a, true));
    }

    static g j(c cVar, d dVar) throws IOException {
        return new g(b(cVar, dVar, C.f21679a));
    }

    static p101u2.h k(c cVar, d dVar) throws IOException {
        return new p101u2.h(a(cVar, h.e(), dVar, D.f21680a));
    }
}
