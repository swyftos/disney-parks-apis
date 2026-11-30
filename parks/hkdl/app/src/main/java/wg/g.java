package wg;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class g<Transcode> {
    private final List<ah.o.a<?>> a = new ArrayList();
    private final List<ug.f> b = new ArrayList();
    private com.bumptech.glide.d c;
    private Object d;
    private int e;
    private int f;
    private Class<?> g;
    private h.e h;
    private ug.i i;
    private Map<Class<?>, ug.m<?>> j;
    private Class<Transcode> k;
    private boolean l;
    private boolean m;
    private ug.f n;
    private com.bumptech.glide.j o;
    private j p;
    private boolean q;
    private boolean r;

    g() {
    }

    void a() {
        this.c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.m = false;
    }

    xg.b b() {
        return this.c.b();
    }

    List<ug.f> c() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            List<ah.o.a<?>> listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                ah.o.a<?> aVar = listG.get(i);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.b.size(); i2++) {
                    if (!this.b.contains(aVar.b.get(i2))) {
                        this.b.add(aVar.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    yg.a d() {
        return this.h.a();
    }

    j e() {
        return this.p;
    }

    int f() {
        return this.f;
    }

    List<ah.o.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List listI = this.c.i().i(this.d);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                ah.o.a<?> aVarA = ((ah.o) listI.get(i)).a(this.d, this.e, this.f, this.i);
                if (aVarA != null) {
                    this.a.add(aVarA);
                }
            }
        }
        return this.a;
    }

    <Data> t<Data, ?, Transcode> h(Class<Data> cls) {
        return this.c.i().h(cls, this.g, this.k);
    }

    Class<?> i() {
        return this.d.getClass();
    }

    List<ah.o<File, ?>> j(File file) throws com.bumptech.glide.l.c {
        return this.c.i().i(file);
    }

    ug.i k() {
        return this.i;
    }

    com.bumptech.glide.j l() {
        return this.o;
    }

    List<Class<?>> m() {
        return this.c.i().j(this.d.getClass(), this.g, this.k);
    }

    <Z> ug.l<Z> n(v<Z> vVar) {
        return this.c.i().k(vVar);
    }

    <T> com.bumptech.glide.load.data.e<T> o(T t) {
        return this.c.i().l(t);
    }

    ug.f p() {
        return this.n;
    }

    <X> ug.d<X> q(X x) throws com.bumptech.glide.l.e {
        return this.c.i().m(x);
    }

    Class<?> r() {
        return this.k;
    }

    <Z> ug.m<Z> s(Class<Z> cls) {
        ug.m<Z> mVar = (ug.m) this.j.get(cls);
        if (mVar == null) {
            for (Map.Entry<Class<?>, ug.m<?>> entry : this.j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    mVar = (ug.m) entry.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return ch.c.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void v(com.bumptech.glide.d dVar, Object obj, ug.f fVar, int i, int i2, j jVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.j jVar2, ug.i iVar, Map<Class<?>, ug.m<?>> map, boolean z, boolean z2, h.e eVar) {
        this.c = dVar;
        this.d = obj;
        this.n = fVar;
        this.e = i;
        this.f = i2;
        this.p = jVar;
        this.g = cls;
        this.h = eVar;
        this.k = cls2;
        this.o = jVar2;
        this.i = iVar;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    boolean w(v<?> vVar) {
        return this.c.i().n(vVar);
    }

    boolean x() {
        return this.r;
    }

    boolean y(ug.f fVar) {
        List<ah.o.a<?>> listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (listG.get(i).a.equals(fVar)) {
                return true;
            }
        }
        return false;
    }
}
