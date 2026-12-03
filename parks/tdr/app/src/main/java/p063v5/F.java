package p063v5;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p059u5.m;
import p059u5.r;

/* JADX INFO: compiled from: MultimapBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class F<K0, V0> {

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class a extends e<Object> {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // v5.F.e
        <K, V> Map<K, Collection<V>> c() {
            return M.c(this.a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class b extends e<K0> {
        final /* synthetic */ Comparator a;

        b(Comparator comparator) {
            this.a = comparator;
        }

        @Override // v5.F.e
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private static final class c<V> implements r<List<V>>, Serializable {
        private final int a;

        c(int i) {
            this.a = C1914h.b(i, "expectedValuesPerKey");
        }

        @Override // p059u5.r
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class d<K0, V0> extends F<K0, V0> {
        d() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> InterfaceC1930y<K, V> e();
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class e<K0> {

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class a extends d<K0, Object> {
            final /* synthetic */ int a;

            a(int i) {
                this.a = i;
            }

            @Override // v5.F.d
            public <K extends K0, V> InterfaceC1930y<K, V> e() {
                return G.b(e.this.c(), new c(this.a));
            }
        }

        e() {
        }

        public d<K0, Object> a() {
            return b(2);
        }

        public d<K0, Object> b(int i) {
            C1914h.b(i, "expectedValuesPerKey");
            return new a(i);
        }

        abstract <K extends K0, V> Map<K, Collection<V>> c();
    }

    /* synthetic */ F(a aVar) {
        this();
    }

    public static e<Object> a() {
        return b(8);
    }

    public static e<Object> b(int i) {
        C1914h.b(i, "expectedKeys");
        return new a(i);
    }

    public static e<Comparable> c() {
        return d(L.c());
    }

    public static <K0> e<K0> d(Comparator<K0> comparator) {
        m.j(comparator);
        return new b(comparator);
    }

    private F() {
    }
}
