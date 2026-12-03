package S3;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FactoryPools.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g<Object> f4219a = new C0046a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // S3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<T> a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // S3.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List<T> list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface d<T> {
        T a();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    private static final class e<T> implements p062m0.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<T> f4220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<T> f4221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p062m0.e<T> f4222c;

        e(p062m0.e<T> eVar, d<T> dVar, g<T> gVar) {
            this.f4222c = eVar;
            this.f4220a = dVar;
            this.f4221b = gVar;
        }

        @Override // p062m0.e
        public boolean a(T t5) {
            if (t5 instanceof f) {
                ((f) t5).g().b(true);
            }
            this.f4221b.a(t5);
            return this.f4222c.a(t5);
        }

        @Override // p062m0.e
        public T b() {
            T tB = this.f4222c.b();
            if (tB == null) {
                tB = this.f4220a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tB.getClass());
                }
            }
            if (tB instanceof f) {
                ((f) tB).g().b(false);
            }
            return tB;
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface f {
        S3.c g();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface g<T> {
        void a(T t5);
    }

    private static <T extends f> p062m0.e<T> a(p062m0.e<T> eVar, d<T> dVar) {
        return b(eVar, dVar, c());
    }

    private static <T> p062m0.e<T> b(p062m0.e<T> eVar, d<T> dVar, g<T> gVar) {
        return new e(eVar, dVar, gVar);
    }

    private static <T> g<T> c() {
        return (g<T>) f4219a;
    }

    public static <T extends f> p062m0.e<T> d(int i5, d<T> dVar) {
        return a(new p062m0.g(i5), dVar);
    }

    public static <T> p062m0.e<List<T>> e() {
        return f(20);
    }

    public static <T> p062m0.e<List<T>> f(int i5) {
        return b(new p062m0.g(i5), new b(), new c());
    }

    /* JADX INFO: renamed from: S3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FactoryPools.java */
    class C0046a implements g<Object> {
        C0046a() {
        }

        @Override // S3.a.g
        public void a(Object obj) {
        }
    }
}
