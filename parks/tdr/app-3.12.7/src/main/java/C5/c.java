package C5;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Component.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<A<? super T>> f1016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<q> f1017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g<T> f1020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<Class<?>> f1021g;

    public static <T> b<T> c(A<T> a10) {
        return new b<>(a10, new A[0]);
    }

    @SafeVarargs
    public static <T> b<T> d(A<T> a10, A<? super T>... aArr) {
        return new b<>(a10, aArr);
    }

    public static <T> b<T> e(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> f(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> c<T> l(final T t10, Class<T> cls) {
        return m(cls).f(new g() { // from class: C5.a
            @Override // C5.g
            public final Object a(d dVar) {
                return c.b(t10, dVar);
            }
        }).d();
    }

    public static <T> b<T> m(Class<T> cls) {
        return e(cls).g();
    }

    @SafeVarargs
    public static <T> c<T> q(final T t10, Class<T> cls, Class<? super T>... clsArr) {
        return f(cls, clsArr).f(new g() { // from class: C5.b
            @Override // C5.g
            public final Object a(d dVar) {
                return c.a(t10, dVar);
            }
        }).d();
    }

    public Set<q> g() {
        return this.f1017c;
    }

    public g<T> h() {
        return this.f1020f;
    }

    public String i() {
        return this.f1015a;
    }

    public Set<A<? super T>> j() {
        return this.f1016b;
    }

    public Set<Class<?>> k() {
        return this.f1021g;
    }

    public boolean n() {
        return this.f1018d == 1;
    }

    public boolean o() {
        return this.f1018d == 2;
    }

    public boolean p() {
        return this.f1019e == 0;
    }

    public c<T> r(g<T> gVar) {
        return new c<>(this.f1015a, this.f1016b, this.f1017c, this.f1018d, this.f1019e, gVar, this.f1021g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f1016b.toArray()) + ">{" + this.f1018d + ", type=" + this.f1019e + ", deps=" + Arrays.toString(this.f1017c.toArray()) + "}";
    }

    /* JADX INFO: compiled from: Component.java */
    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<A<? super T>> f1023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<q> f1024c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1025d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1026e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private g<T> f1027f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Set<Class<?>> f1028g;

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> g() {
            this.f1026e = 1;
            return this;
        }

        private b<T> i(int i10) {
            z.d(this.f1025d == 0, "Instantiation type has already been set.");
            this.f1025d = i10;
            return this;
        }

        private void j(A<?> a10) {
            z.a(!this.f1023b.contains(a10), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(q qVar) {
            z.c(qVar, "Null dependency");
            j(qVar.c());
            this.f1024c.add(qVar);
            return this;
        }

        public b<T> c() {
            return i(1);
        }

        public c<T> d() {
            z.d(this.f1027f != null, "Missing required property: factory.");
            return new c<>(this.f1022a, new HashSet(this.f1023b), new HashSet(this.f1024c), this.f1025d, this.f1026e, this.f1027f, this.f1028g);
        }

        public b<T> e() {
            return i(2);
        }

        public b<T> f(g<T> gVar) {
            this.f1027f = (g) z.c(gVar, "Null factory");
            return this;
        }

        public b<T> h(String str) {
            this.f1022a = str;
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.f1022a = null;
            HashSet hashSet = new HashSet();
            this.f1023b = hashSet;
            this.f1024c = new HashSet();
            this.f1025d = 0;
            this.f1026e = 0;
            this.f1028g = new HashSet();
            z.c(cls, "Null interface");
            hashSet.add(A.b(cls));
            for (Class<? super T> cls2 : clsArr) {
                z.c(cls2, "Null interface");
                this.f1023b.add(A.b(cls2));
            }
        }

        @SafeVarargs
        private b(A<T> a10, A<? super T>... aArr) {
            this.f1022a = null;
            HashSet hashSet = new HashSet();
            this.f1023b = hashSet;
            this.f1024c = new HashSet();
            this.f1025d = 0;
            this.f1026e = 0;
            this.f1028g = new HashSet();
            z.c(a10, "Null interface");
            hashSet.add(a10);
            for (A<? super T> a11 : aArr) {
                z.c(a11, "Null interface");
            }
            Collections.addAll(this.f1023b, aArr);
        }
    }

    private c(String str, Set<A<? super T>> set, Set<q> set2, int i10, int i11, g<T> gVar, Set<Class<?>> set3) {
        this.f1015a = str;
        this.f1016b = Collections.unmodifiableSet(set);
        this.f1017c = Collections.unmodifiableSet(set2);
        this.f1018d = i10;
        this.f1019e = i11;
        this.f1020f = gVar;
        this.f1021g = Collections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object a(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, d dVar) {
        return obj;
    }
}
