package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f7480a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f7481b = new g0();

    static f0 a() {
        return f7480a;
    }

    static f0 b() {
        return f7481b;
    }

    private static f0 c() {
        if (c1.f7428d) {
            return null;
        }
        try {
            return (f0) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
