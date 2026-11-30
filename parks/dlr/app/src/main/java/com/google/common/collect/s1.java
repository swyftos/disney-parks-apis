package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class s1<K0, V0> {

    class a extends e<Object> {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // com.google.common.collect.s1.e
        <K, V> Map<K, Collection<V>> c() {
            return e2.c(this.a);
        }
    }

    class b extends e<K0> {
        final /* synthetic */ Comparator a;

        b(Comparator comparator) {
            this.a = comparator;
        }

        @Override // com.google.common.collect.s1.e
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.a);
        }
    }

    private static final class c<V> implements com.google.common.base.z<List<V>>, Serializable {
        private final int a;

        c(int i) {
            this.a = r.b(i, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.z
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.a);
        }
    }

    public static abstract class d<K0, V0> extends s1<K0, V0> {
        d() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> m1<K, V> e();
    }

    public static abstract class e<K0> {

        class a extends d<K0, Object> {
            final /* synthetic */ int a;
            final /* synthetic */ e b;

            a(e eVar, int i) {
                this.a = i;
                this.b = eVar;
            }

            @Override // com.google.common.collect.s1.d
            public <K extends K0, V> m1<K, V> e() {
                return t1.d(this.b.c(), new c(this.a));
            }
        }

        e() {
        }

        public d<K0, Object> a() {
            return b(2);
        }

        public d<K0, Object> b(int i) {
            r.b(i, "expectedValuesPerKey");
            return new a(this, i);
        }

        abstract <K extends K0, V> Map<K, Collection<V>> c();
    }

    /* synthetic */ s1(a aVar) {
        this();
    }

    public static e<Object> a() {
        return b(8);
    }

    public static e<Object> b(int i) {
        r.b(i, "expectedKeys");
        return new a(i);
    }

    public static e<Comparable> c() {
        return d(d2.natural());
    }

    public static <K0> e<K0> d(Comparator<K0> comparator) {
        com.google.common.base.s.s(comparator);
        return new b(comparator);
    }

    private s1() {
    }
}
