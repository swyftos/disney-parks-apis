package p303x2;

import A2.a;
import java.io.IOException;
import java.util.List;
import p173n2.d;
import p251t2.b;
import p251t2.f;
import p251t2.g;
import p251t2.j;
import p316y2.c;
import p329z2.h;

/* JADX INFO: renamed from: x2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatableValueParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5681d {
    private static <T> List<a<T>> a(c cVar, float f10, d dVar, J<T> j10) throws IOException {
        return r.a(cVar, dVar, f10, j10, false);
    }

    private static <T> List<a<T>> b(c cVar, d dVar, J<T> j10) throws IOException {
        return r.a(cVar, dVar, 1.0f, j10, false);
    }

    static p251t2.a c(c cVar, d dVar) throws IOException {
        return new p251t2.a(b(cVar, dVar, C5683f.f60338a));
    }

    static j d(c cVar, d dVar) throws IOException {
        return new j(b(cVar, dVar, C5685h.f60340a));
    }

    public static b e(c cVar, d dVar) throws IOException {
        return f(cVar, dVar, true);
    }

    public static b f(c cVar, d dVar, boolean z10) throws IOException {
        return new b(a(cVar, z10 ? h.e() : 1.0f, dVar, C5686i.f60342a));
    }

    static p251t2.c g(c cVar, d dVar, int i10) throws IOException {
        return new p251t2.c(b(cVar, dVar, new l(i10)));
    }

    static p251t2.d h(c cVar, d dVar) throws IOException {
        return new p251t2.d(b(cVar, dVar, o.f60352a));
    }

    static f i(c cVar, d dVar) throws IOException {
        return new f(r.a(cVar, dVar, h.e(), y.f60370a, true));
    }

    static g j(c cVar, d dVar) throws IOException {
        return new g(b(cVar, dVar, C.f60323a));
    }

    static p251t2.h k(c cVar, d dVar) throws IOException {
        return new p251t2.h(a(cVar, h.e(), dVar, D.f60324a));
    }
}
