package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class z2 {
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

    static abstract class b<R, C, V> implements y2.a<R, C, V> {
        b() {
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof y2.a) {
                y2.a aVar = (y2.a) obj;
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

        @Override // com.google.common.collect.y2.a
        public C a() {
            return this.b;
        }

        @Override // com.google.common.collect.y2.a
        public R b() {
            return this.a;
        }

        @Override // com.google.common.collect.y2.a
        public V getValue() {
            return this.c;
        }
    }

    static boolean a(y2<?, ?, ?> y2Var, Object obj) {
        if (obj == y2Var) {
            return true;
        }
        if (obj instanceof y2) {
            return y2Var.d().equals(((y2) obj).d());
        }
        return false;
    }

    public static <R, C, V> y2.a<R, C, V> b(R r, C c2, V v) {
        return new c(r, c2, v);
    }
}
