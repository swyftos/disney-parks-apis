package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w0 f7903a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w0 f7904b = new x0();

    static w0 a() {
        return f7903a;
    }

    static w0 b() {
        return f7904b;
    }

    private static w0 c() {
        if (c1.f7693d) {
            return null;
        }
        try {
            return (w0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
