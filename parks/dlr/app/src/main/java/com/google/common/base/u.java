package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class u {

    private static class b<T> implements t<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends t<? super T>> a;

        @Override // com.google.common.base.t
        public boolean apply(T t) {
            for (int i = 0; i < this.a.size(); i++) {
                if (!this.a.get(i).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.t
        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode() + 306654252;
        }

        public String toString() {
            return u.k("and", this.a);
        }

        private b(List<? extends t<? super T>> list) {
            this.a = list;
        }
    }

    private static class c<A, B> implements t<A>, Serializable {
        private static final long serialVersionUID = 0;
        final t<B> a;
        final k<A, ? extends B> b;

        @Override // com.google.common.base.t
        public boolean apply(A a) {
            return this.a.apply(this.b.apply(a));
        }

        @Override // com.google.common.base.t
        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.b.equals(cVar.b) && this.a.equals(cVar.a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        public String toString() {
            return this.a + "(" + this.b + ")";
        }

        private c(t<B> tVar, k<A, ? extends B> kVar) {
            this.a = (t) s.s(tVar);
            this.b = (k) s.s(kVar);
        }
    }

    private static class d<T> implements t<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> a;

        @Override // com.google.common.base.t
        public boolean apply(T t) {
            return this.a.isInstance(t);
        }

        @Override // com.google.common.base.t
        public boolean equals(Object obj) {
            return (obj instanceof d) && this.a == ((d) obj).a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.a.getName() + ")";
        }

        private d(Class<?> cls) {
            this.a = (Class) s.s(cls);
        }
    }

    private static class e implements t<Object>, Serializable {
        private static final long serialVersionUID = 0;
        private final Object a;

        <T> t<T> a() {
            return this;
        }

        @Override // com.google.common.base.t
        public boolean apply(Object obj) {
            return this.a.equals(obj);
        }

        @Override // com.google.common.base.t
        public boolean equals(Object obj) {
            if (obj instanceof e) {
                return this.a.equals(((e) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.a + ")";
        }

        private e(Object obj) {
            this.a = obj;
        }
    }

    private static class f<T> implements t<T>, Serializable {
        private static final long serialVersionUID = 0;
        final t<T> a;

        f(t<T> tVar) {
            this.a = (t) s.s(tVar);
        }

        @Override // com.google.common.base.t
        public boolean apply(T t) {
            return !this.a.apply(t);
        }

        @Override // com.google.common.base.t
        public boolean equals(Object obj) {
            if (obj instanceof f) {
                return this.a.equals(((f) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return ~this.a.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.a + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static abstract class g implements t<Object> {
        public static final g ALWAYS_TRUE = new a("ALWAYS_TRUE", 0);
        public static final g ALWAYS_FALSE = new b("ALWAYS_FALSE", 1);
        public static final g IS_NULL = new c("IS_NULL", 2);
        public static final g NOT_NULL = new d("NOT_NULL", 3);
        private static final /* synthetic */ g[] $VALUES = $values();

        final enum a extends g {
            a(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.base.u.g, com.google.common.base.t
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        final enum b extends g {
            b(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.base.u.g, com.google.common.base.t
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        final enum c extends g {
            c(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.base.u.g, com.google.common.base.t
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        final enum d extends g {
            d(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.base.u.g, com.google.common.base.t
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        private static /* synthetic */ g[] $values() {
            return new g[]{ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL};
        }

        private g(String str, int i) {
            super(str, i);
        }

        public static g valueOf(String str) {
            return (g) Enum.valueOf(g.class, str);
        }

        public static g[] values() {
            return (g[]) $VALUES.clone();
        }

        @Override // com.google.common.base.t
        public abstract /* synthetic */ boolean apply(Object obj);

        <T> t<T> withNarrowedType() {
            return this;
        }
    }

    public static <T> t<T> b() {
        return g.ALWAYS_TRUE.withNarrowedType();
    }

    public static <T> t<T> c(t<? super T> tVar, t<? super T> tVar2) {
        return new b(d((t) s.s(tVar), (t) s.s(tVar2)));
    }

    private static <T> List<t<? super T>> d(t<? super T> tVar, t<? super T> tVar2) {
        return Arrays.asList(tVar, tVar2);
    }

    public static <A, B> t<A> e(t<B> tVar, k<A, ? extends B> kVar) {
        return new c(tVar, kVar);
    }

    public static <T> t<T> f(T t) {
        return t == null ? h() : new e(t).a();
    }

    public static <T> t<T> g(Class<?> cls) {
        return new d(cls);
    }

    public static <T> t<T> h() {
        return g.IS_NULL.withNarrowedType();
    }

    public static <T> t<T> i(t<T> tVar) {
        return new f(tVar);
    }

    public static <T> t<T> j() {
        return g.NOT_NULL.withNarrowedType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(String str, Iterable<?> iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
