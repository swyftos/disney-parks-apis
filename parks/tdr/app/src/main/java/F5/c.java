package F5;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Component.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c<T> {
    private final String a;
    private final Set<A<? super T>> b;
    private final Set<q> c;
    private final int d;
    private final int e;
    private final g<T> f;
    private final Set<Class<?>> g;

    public static <T> b<T> c(A<T> a2) {
        return new b<>(a2, new A[0]);
    }

    @SafeVarargs
    public static <T> b<T> d(A<T> a2, A<? super T>... aArr) {
        return new b<>(a2, aArr);
    }

    public static <T> b<T> e(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> f(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> c<T> l(final T t, Class<T> cls) {
        return m(cls).f(new g() { // from class: F5.a
            @Override // F5.g
            public final Object a(d dVar) {
                return c.b(t, dVar);
            }
        }).d();
    }

    public static <T> b<T> m(Class<T> cls) {
        return e(cls).g();
    }

    @SafeVarargs
    public static <T> c<T> q(final T t, Class<T> cls, Class<? super T>... clsArr) {
        return f(cls, clsArr).f(new g() { // from class: F5.b
            @Override // F5.g
            public final Object a(d dVar) {
                return c.a(t, dVar);
            }
        }).d();
    }

    public Set<q> g() {
        return this.c;
    }

    public g<T> h() {
        return this.f;
    }

    public String i() {
        return this.a;
    }

    public Set<A<? super T>> j() {
        return this.b;
    }

    public Set<Class<?>> k() {
        return this.g;
    }

    public boolean n() {
        return this.d == 1;
    }

    public boolean o() {
        return this.d == 2;
    }

    public boolean p() {
        return this.e == 0;
    }

    public c<T> r(g<T> gVar) {
        return new c<>(this.a, this.b, this.c, this.d, this.e, gVar, this.g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }

    /* JADX INFO: compiled from: Component.java */
    public static class b<T> {
        private String a;
        private final Set<A<? super T>> b;
        private final Set<q> c;
        private int d;
        private int e;
        private g<T> f;
        private final Set<Class<?>> g;

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> g() {
            this.e = 1;
            return this;
        }

        private b<T> i(int i) {
            z.d(this.d == 0, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        private void j(A<?> a) {
            z.a(!this.b.contains(a), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(q qVar) {
            z.c(qVar, "Null dependency");
            j(qVar.c());
            this.c.add(qVar);
            return this;
        }

        public b<T> c() {
            return i(1);
        }

        public c<T> d() {
            z.d(this.f != null, "Missing required property: factory.");
            return new c<>(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        public b<T> e() {
            return i(2);
        }

        public b<T> f(g<T> gVar) {
            this.f = (g) z.c(gVar, "Null factory");
            return this;
        }

        public b<T> h(String str) {
            this.a = str;
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            z.c(cls, "Null interface");
            hashSet.add(A.b(cls));
            for (Class<? super T> cls2 : clsArr) {
                z.c(cls2, "Null interface");
                this.b.add(A.b(cls2));
            }
        }

        @SafeVarargs
        private b(A<T> a, A<? super T>... aArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            z.c(a, "Null interface");
            hashSet.add(a);
            for (A<? super T> a2 : aArr) {
                z.c(a2, "Null interface");
            }
            Collections.addAll(this.b, aArr);
        }
    }

    private c(String str, Set<A<? super T>> set, Set<q> set2, int i, int i2, g<T> gVar, Set<Class<?>> set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = gVar;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object a(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, d dVar) {
        return obj;
    }
}
