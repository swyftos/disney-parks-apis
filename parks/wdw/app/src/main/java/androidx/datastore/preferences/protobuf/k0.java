package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class k0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f7530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f7531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f7532c;

    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s1.b f7533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f7534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s1.b f7535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f7536d;

        public a(s1.b bVar, K k6, s1.b bVar2, V v5) {
            this.f7533a = bVar;
            this.f7534b = k6;
            this.f7535c = bVar2;
            this.f7536d = v5;
        }
    }

    private k0(s1.b bVar, K k6, s1.b bVar2, V v5) {
        this.f7530a = new a<>(bVar, k6, bVar2, v5);
        this.f7531b = k6;
        this.f7532c = v5;
    }

    static <K, V> int b(a<K, V> aVar, K k6, V v5) {
        return t.d(aVar.f7533a, 1, k6) + t.d(aVar.f7535c, 2, v5);
    }

    public static <K, V> k0<K, V> d(s1.b bVar, K k6, s1.b bVar2, V v5) {
        return new k0<>(bVar, k6, bVar2, v5);
    }

    static <K, V> void e(j jVar, a<K, V> aVar, K k6, V v5) throws IOException {
        t.A(jVar, aVar.f7533a, 1, k6);
        t.A(jVar, aVar.f7535c, 2, v5);
    }

    public int a(int i6, K k6, V v5) {
        return j.U(i6) + j.C(b(this.f7530a, k6, v5));
    }

    a<K, V> c() {
        return this.f7530a;
    }
}
