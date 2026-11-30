package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f7745a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f7746b = new g0();

    static f0 a() {
        return f7745a;
    }

    static f0 b() {
        return f7746b;
    }

    private static f0 c() {
        if (c1.f7693d) {
            return null;
        }
        try {
            return (f0) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
