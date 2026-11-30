package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public final class d3 {
    private static final com.google.common.base.k<? extends Map<?, ?>, ? extends Map<?, ?>> a = new a();

    class a implements com.google.common.base.k<Map<Object, Object>, Map<Object, Object>> {
        a() {
        }

        @Override // com.google.common.base.k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Object, Object> apply(Map<Object, Object> map) {
            return Collections.unmodifiableMap(map);
        }
    }

    static abstract class b<R, C, V> implements c3.a<R, C, V> {
        b() {
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof c3.a) {
                c3.a aVar = (c3.a) obj;
                if (com.google.common.base.o.a(b(), aVar.b()) && com.google.common.base.o.a(a(), aVar.a()) && com.google.common.base.o.a(getValue(), aVar.getValue())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.o.b(b(), a(), getValue());
        }

        public String toString() {
            return "(" + b() + "," + a() + ")=" + getValue();
        }
    }

    static final class c<R, C, V> extends b<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final R a;
        private final C b;
        private final V c;

        c(R r, C c, V v) {
            this.a = r;
            this.b = c;
            this.c = v;
        }

        @Override // com.google.common.collect.c3.a
        public C a() {
            return this.b;
        }

        @Override // com.google.common.collect.c3.a
        public R b() {
            return this.a;
        }

        @Override // com.google.common.collect.c3.a
        public V getValue() {
            return this.c;
        }
    }

    static boolean a(c3<?, ?, ?> c3Var, Object obj) {
        if (obj == c3Var) {
            return true;
        }
        if (obj instanceof c3) {
            return c3Var.d().equals(((c3) obj).d());
        }
        return false;
    }

    public static <R, C, V> c3.a<R, C, V> b(R r, C c2, V v) {
        return new c(r, c2, v);
    }
}
