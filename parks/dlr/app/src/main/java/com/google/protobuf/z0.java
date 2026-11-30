package com.google.protobuf;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class z0<K, V> {
    private final b<K, V> a;
    private final K b;
    private final V c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e3.b.values().length];
            a = iArr;
            try {
                iArr[e3.b.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e3.b.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e3.b.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static class b<K, V> {
        public final e3.b a;
        public final K b;
        public final e3.b c;
        public final V d;

        public b(e3.b bVar, K k, e3.b bVar2, V v) {
            this.a = bVar;
            this.b = k;
            this.c = bVar2;
            this.d = v;
        }
    }

    private z0(e3.b bVar, K k, e3.b bVar2, V v) {
        this.a = new b<>(bVar, k, bVar2, v);
        this.b = k;
        this.c = v;
    }

    static <K, V> int b(b<K, V> bVar, K k, V v) {
        return f0.l(bVar.a, 1, k) + f0.l(bVar.c, 2, v);
    }

    public static <K, V> z0<K, V> d(e3.b bVar, K k, e3.b bVar2, V v) {
        return new z0<>(bVar, k, bVar2, v);
    }

    static <K, V> Map.Entry<K, V> e(k kVar, b<K, V> bVar, z zVar) throws IOException {
        Object objF = bVar.b;
        Object objF2 = bVar.d;
        while (true) {
            int iL = kVar.L();
            if (iL == 0) {
                break;
            }
            if (iL == e3.c(1, bVar.a.getWireType())) {
                objF = f(kVar, zVar, bVar.a, objF);
            } else if (iL == e3.c(2, bVar.c.getWireType())) {
                objF2 = f(kVar, zVar, bVar.c, objF2);
            } else if (!kVar.P(iL)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objF, objF2);
    }

    static <T> T f(k kVar, z zVar, e3.b bVar, T t) throws IOException {
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            k1.a builder = ((k1) t).toBuilder();
            kVar.C(builder, zVar);
            return (T) builder.buildPartial();
        }
        if (i == 2) {
            return (T) Integer.valueOf(kVar.u());
        }
        if (i != 3) {
            return (T) f0.L(kVar, bVar, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    static <K, V> void g(m mVar, b<K, V> bVar, K k, V v) throws IOException {
        f0.O(mVar, bVar.a, 1, k);
        f0.O(mVar, bVar.c, 2, v);
    }

    public int a(int i, K k, V v) {
        return m.W(i) + m.E(b(this.a, k, v));
    }

    b<K, V> c() {
        return this.a;
    }
}
