package R3;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FactoryPools.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g<Object> f10525a = new C0109a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // R3.a.d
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

        @Override // R3.a.g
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
    private static final class e<T> implements p146l0.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<T> f10526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<T> f10527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p146l0.e<T> f10528c;

        e(p146l0.e<T> eVar, d<T> dVar, g<T> gVar) {
            this.f10528c = eVar;
            this.f10526a = dVar;
            this.f10527b = gVar;
        }

        @Override // p146l0.e
        public boolean a(T t10) {
            if (t10 instanceof f) {
                ((f) t10).g().b(true);
            }
            this.f10527b.a(t10);
            return this.f10528c.a(t10);
        }

        @Override // p146l0.e
        public T b() {
            T tB = this.f10528c.b();
            if (tB == null) {
                tB = this.f10526a.a();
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
        R3.c g();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface g<T> {
        void a(T t10);
    }

    private static <T extends f> p146l0.e<T> a(p146l0.e<T> eVar, d<T> dVar) {
        return b(eVar, dVar, c());
    }

    private static <T> p146l0.e<T> b(p146l0.e<T> eVar, d<T> dVar, g<T> gVar) {
        return new e(eVar, dVar, gVar);
    }

    private static <T> g<T> c() {
        return (g<T>) f10525a;
    }

    public static <T extends f> p146l0.e<T> d(int i10, d<T> dVar) {
        return a(new p146l0.g(i10), dVar);
    }

    public static <T> p146l0.e<List<T>> e() {
        return f(20);
    }

    public static <T> p146l0.e<List<T>> f(int i10) {
        return b(new p146l0.g(i10), new b(), new c());
    }

    /* JADX INFO: renamed from: R3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FactoryPools.java */
    class C0109a implements g<Object> {
        C0109a() {
        }

        @Override // R3.a.g
        public void a(Object obj) {
        }
    }
}
