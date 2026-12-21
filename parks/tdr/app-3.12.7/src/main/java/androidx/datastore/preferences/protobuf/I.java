package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class I<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f18047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f18048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f18049c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q0.b f18050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f18051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q0.b f18052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f18053d;

        public a(q0.b bVar, K k10, q0.b bVar2, V v10) {
            this.f18050a = bVar;
            this.f18051b = k10;
            this.f18052c = bVar2;
            this.f18053d = v10;
        }
    }

    private I(q0.b bVar, K k10, q0.b bVar2, V v10) {
        this.f18047a = new a<>(bVar, k10, bVar2, v10);
        this.f18048b = k10;
        this.f18049c = v10;
    }

    static <K, V> int b(a<K, V> aVar, K k10, V v10) {
        return C2294s.d(aVar.f18050a, 1, k10) + C2294s.d(aVar.f18052c, 2, v10);
    }

    public static <K, V> I<K, V> d(q0.b bVar, K k10, q0.b bVar2, V v10) {
        return new I<>(bVar, k10, bVar2, v10);
    }

    static <K, V> void e(CodedOutputStream codedOutputStream, a<K, V> aVar, K k10, V v10) throws IOException {
        C2294s.A(codedOutputStream, aVar.f18050a, 1, k10);
        C2294s.A(codedOutputStream, aVar.f18052c, 2, v10);
    }

    public int a(int i10, K k10, V v10) {
        return CodedOutputStream.U(i10) + CodedOutputStream.C(b(this.f18047a, k10, v10));
    }

    a<K, V> c() {
        return this.f18047a;
    }
}
