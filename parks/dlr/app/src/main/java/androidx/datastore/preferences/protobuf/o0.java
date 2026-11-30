package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m0 f7736a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m0 f7737b = new n0();

    static m0 a() {
        return f7736a;
    }

    static m0 b() {
        return f7737b;
    }

    private static m0 c() {
        if (c1.f7611d) {
            return null;
        }
        try {
            return (m0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
