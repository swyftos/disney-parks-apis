package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class r {

    private static class b<T> implements q<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends q<? super T>> a;

        @Override // com.google.common.base.q
        public boolean apply(T t) {
            for (int i = 0; i < this.a.size(); i++) {
                if (!this.a.get(i).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.q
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
            return r.i("and", this.a);
        }

        private b(List<? extends q<? super T>> list) {
            this.a = list;
        }
    }

    private static class c implements q<Object>, Serializable {
        private static final long serialVersionUID = 0;
        private final Object a;

        <T> q<T> a() {
            return this;
        }

        @Override // com.google.common.base.q
        public boolean apply(Object obj) {
            return this.a.equals(obj);
        }

        @Override // com.google.common.base.q
        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return this.a.equals(((c) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.a + ")";
        }

        private c(Object obj) {
            this.a = obj;
        }
    }

    private static class d<T> implements q<T>, Serializable {
        private static final long serialVersionUID = 0;
        final q<T> a;

        d(q<T> qVar) {
            this.a = (q) p.s(qVar);
        }

        @Override // com.google.common.base.q
        public boolean apply(T t) {
            return !this.a.apply(t);
        }

        @Override // com.google.common.base.q
        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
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
    static abstract class e implements q<Object> {
        public static final e ALWAYS_TRUE = new a("ALWAYS_TRUE", 0);
        public static final e ALWAYS_FALSE = new b("ALWAYS_FALSE", 1);
        public static final e IS_NULL = new c("IS_NULL", 2);
        public static final e NOT_NULL = new d("NOT_NULL", 3);
        private static final /* synthetic */ e[] $VALUES = $values();

        final enum a extends e {
            a(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.base.r.e, com.google.common.base.q
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        final enum b extends e {
            b(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.base.r.e, com.google.common.base.q
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        final enum c extends e {
            c(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.base.r.e, com.google.common.base.q
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        final enum d extends e {
            d(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.base.r.e, com.google.common.base.q
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        private static /* synthetic */ e[] $values() {
            return new e[]{ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL};
        }

        private e(String str, int i) {
            super(str, i);
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }

        @Override // com.google.common.base.q
        public abstract /* synthetic */ boolean apply(Object obj);

        <T> q<T> withNarrowedType() {
            return this;
        }
    }

    public static <T> q<T> b() {
        return e.ALWAYS_TRUE.withNarrowedType();
    }

    public static <T> q<T> c(q<? super T> qVar, q<? super T> qVar2) {
        return new b(d((q) p.s(qVar), (q) p.s(qVar2)));
    }

    private static <T> List<q<? super T>> d(q<? super T> qVar, q<? super T> qVar2) {
        return Arrays.asList(qVar, qVar2);
    }

    public static <T> q<T> e(T t) {
        return t == null ? f() : new c(t).a();
    }

    public static <T> q<T> f() {
        return e.IS_NULL.withNarrowedType();
    }

    public static <T> q<T> g(q<T> qVar) {
        return new d(qVar);
    }

    public static <T> q<T> h() {
        return e.NOT_NULL.withNarrowedType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String i(String str, Iterable<?> iterable) {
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
