package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class j0<K, V> {
    private final a<K, V> a;
    private final K b;
    private final V c;

    static class a<K, V> {
        public final s1.b a;
        public final K b;
        public final s1.b c;
        public final V d;

        public a(s1.b bVar, K k, s1.b bVar2, V v) {
            this.a = bVar;
            this.b = k;
            this.c = bVar2;
            this.d = v;
        }
    }

    private j0(s1.b bVar, K k, s1.b bVar2, V v) {
        this.a = new a<>(bVar, k, bVar2, v);
        this.b = k;
        this.c = v;
    }

    static <K, V> int b(a<K, V> aVar, K k, V v) {
        return u.d(aVar.a, 1, k) + u.d(aVar.c, 2, v);
    }

    public static <K, V> j0<K, V> d(s1.b bVar, K k, s1.b bVar2, V v) {
        return new j0<>(bVar, k, bVar2, v);
    }

    static <K, V> void e(k kVar, a<K, V> aVar, K k, V v) throws IOException {
        u.A(kVar, aVar.a, 1, k);
        u.A(kVar, aVar.c, 2, v);
    }

    public int a(int i, K k, V v) {
        return k.T(i) + k.C(b(this.a, k, v));
    }

    a<K, V> c() {
        return this.a;
    }
}
