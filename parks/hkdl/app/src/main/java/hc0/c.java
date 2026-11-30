package hc0;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c<T> {
    private final String a;
    private final Set<d0<? super T>> b;
    private final Set<q> c;
    private final int d;
    private final int e;
    private final g<T> f;
    private final Set<Class<?>> g;

    public static /* synthetic */ Object a(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, d dVar) {
        return obj;
    }

    public static <T> b<T> c(d0<T> d0Var) {
        return new b<>(d0Var, new d0[0]);
    }

    @SafeVarargs
    public static <T> b<T> d(d0<T> d0Var, d0<? super T>... d0VarArr) {
        return new b<>(d0Var, d0VarArr);
    }

    public static <T> b<T> e(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> f(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> c<T> l(final T t, Class<T> cls) {
        return m(cls).e(new g() { // from class: hc0.a
            @Override // hc0.g
            public final Object a(d dVar) {
                return c.b(t, dVar);
            }
        }).d();
    }

    public static <T> b<T> m(Class<T> cls) {
        return e(cls).f();
    }

    @SafeVarargs
    public static <T> c<T> q(final T t, Class<T> cls, Class<? super T>... clsArr) {
        return f(cls, clsArr).e(new g() { // from class: hc0.b
            @Override // hc0.g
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

    public Set<d0<? super T>> j() {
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

    public static class b<T> {
        private String a;
        private final Set<d0<? super T>> b;
        private final Set<q> c;
        private int d;
        private int e;
        private g<T> f;
        private final Set<Class<?>> g;

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> f() {
            this.e = 1;
            return this;
        }

        private b<T> h(int i) {
            c0.d(this.d == 0, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        private void i(d0<?> d0Var) {
            c0.a(!this.b.contains(d0Var), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(q qVar) {
            c0.c(qVar, "Null dependency");
            i(qVar.b());
            this.c.add(qVar);
            return this;
        }

        public b<T> c() {
            return h(1);
        }

        public c<T> d() {
            c0.d(this.f != null, "Missing required property: factory.");
            return new c<>(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        public b<T> e(g<T> gVar) {
            this.f = (g) c0.c(gVar, "Null factory");
            return this;
        }

        public b<T> g(String str) {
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
            c0.c(cls, "Null interface");
            hashSet.add(d0.b(cls));
            for (Class<? super T> cls2 : clsArr) {
                c0.c(cls2, "Null interface");
                this.b.add(d0.b(cls2));
            }
        }

        @SafeVarargs
        private b(d0<T> d0Var, d0<? super T>... d0VarArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            c0.c(d0Var, "Null interface");
            hashSet.add(d0Var);
            for (d0<? super T> d0Var2 : d0VarArr) {
                c0.c(d0Var2, "Null interface");
            }
            Collections.addAll(this.b, d0VarArr);
        }
    }

    private c(String str, Set<d0<? super T>> set, Set<q> set2, int i, int i2, g<T> gVar, Set<Class<?>> set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = gVar;
        this.g = Collections.unmodifiableSet(set3);
    }
}
