package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w0 f7638a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w0 f7639b = new x0();

    static w0 a() {
        return f7638a;
    }

    static w0 b() {
        return f7639b;
    }

    private static w0 c() {
        if (c1.f7428d) {
            return null;
        }
        try {
            return (w0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
