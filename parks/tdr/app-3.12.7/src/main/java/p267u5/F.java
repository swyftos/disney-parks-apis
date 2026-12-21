package p267u5;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p254t5.m;
import p254t5.r;

/* JADX INFO: compiled from: MultimapBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class F<K0, V0> {

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class a extends e<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f55099a;

        a(int i10) {
            this.f55099a = i10;
        }

        @Override // u5.F.e
        <K, V> Map<K, Collection<V>> c() {
            return M.c(this.f55099a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class b extends e<K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f55100a;

        b(Comparator comparator) {
            this.f55100a = comparator;
        }

        @Override // u5.F.e
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.f55100a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private static final class c<V> implements r<List<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f55101a;

        c(int i10) {
            this.f55101a = C5162h.b(i10, "expectedValuesPerKey");
        }

        @Override // p254t5.r
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.f55101a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class d<K0, V0> extends F<K0, V0> {
        d() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> InterfaceC5178y<K, V> e();
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class e<K0> {

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class a extends d<K0, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f55102a;

            a(int i10) {
                this.f55102a = i10;
            }

            @Override // u5.F.d
            public <K extends K0, V> InterfaceC5178y<K, V> e() {
                return G.b(e.this.c(), new c(this.f55102a));
            }
        }

        e() {
        }

        public d<K0, Object> a() {
            return b(2);
        }

        public d<K0, Object> b(int i10) {
            C5162h.b(i10, "expectedValuesPerKey");
            return new a(i10);
        }

        abstract <K extends K0, V> Map<K, Collection<V>> c();
    }

    /* synthetic */ F(a aVar) {
        this();
    }

    public static e<Object> a() {
        return b(8);
    }

    public static e<Object> b(int i10) {
        C5162h.b(i10, "expectedKeys");
        return new a(i10);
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
