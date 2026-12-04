package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class I<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f8695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f8696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f8697c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q0.b f8698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f8699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q0.b f8700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f8701d;

        public a(q0.b bVar, K k5, q0.b bVar2, V v4) {
            this.f8698a = bVar;
            this.f8699b = k5;
            this.f8700c = bVar2;
            this.f8701d = v4;
        }
    }

    private I(q0.b bVar, K k5, q0.b bVar2, V v4) {
        this.f8695a = new a<>(bVar, k5, bVar2, v4);
        this.f8696b = k5;
        this.f8697c = v4;
    }

    static <K, V> int b(a<K, V> aVar, K k5, V v4) {
        return C0821s.d(aVar.f8698a, 1, k5) + C0821s.d(aVar.f8700c, 2, v4);
    }

    public static <K, V> I<K, V> d(q0.b bVar, K k5, q0.b bVar2, V v4) {
        return new I<>(bVar, k5, bVar2, v4);
    }

    static <K, V> void e(CodedOutputStream codedOutputStream, a<K, V> aVar, K k5, V v4) throws IOException {
        C0821s.A(codedOutputStream, aVar.f8698a, 1, k5);
        C0821s.A(codedOutputStream, aVar.f8700c, 2, v4);
    }

    public int a(int i5, K k5, V v4) {
        return CodedOutputStream.U(i5) + CodedOutputStream.C(b(this.f8695a, k5, v4));
    }

    a<K, V> c() {
        return this.f8695a;
    }
}
