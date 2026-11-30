package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f7663a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f7664b = new g0();

    static f0 a() {
        return f7663a;
    }

    static f0 b() {
        return f7664b;
    }

    private static f0 c() {
        if (c1.f7611d) {
            return null;
        }
        try {
            return (f0) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
