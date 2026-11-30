package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class k0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f7795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f7796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f7797c;

    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s1.b f7798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f7799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s1.b f7800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f7801d;

        public a(s1.b bVar, K k6, s1.b bVar2, V v6) {
            this.f7798a = bVar;
            this.f7799b = k6;
            this.f7800c = bVar2;
            this.f7801d = v6;
        }
    }

    private k0(s1.b bVar, K k6, s1.b bVar2, V v6) {
        this.f7795a = new a<>(bVar, k6, bVar2, v6);
        this.f7796b = k6;
        this.f7797c = v6;
    }

    static <K, V> int b(a<K, V> aVar, K k6, V v6) {
        return t.d(aVar.f7798a, 1, k6) + t.d(aVar.f7800c, 2, v6);
    }

    public static <K, V> k0<K, V> d(s1.b bVar, K k6, s1.b bVar2, V v6) {
        return new k0<>(bVar, k6, bVar2, v6);
    }

    static <K, V> void e(j jVar, a<K, V> aVar, K k6, V v6) throws IOException {
        t.A(jVar, aVar.f7798a, 1, k6);
        t.A(jVar, aVar.f7800c, 2, v6);
    }

    public int a(int i6, K k6, V v6) {
        return j.U(i6) + j.C(b(this.f7795a, k6, v6));
    }

    a<K, V> c() {
        return this.f7795a;
    }
}
