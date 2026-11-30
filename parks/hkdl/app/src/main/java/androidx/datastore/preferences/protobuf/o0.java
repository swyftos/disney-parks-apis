package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m0 f7818a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m0 f7819b = new n0();

    static m0 a() {
        return f7818a;
    }

    static m0 b() {
        return f7819b;
    }

    private static m0 c() {
        if (c1.f7693d) {
            return null;
        }
        try {
            return (m0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
