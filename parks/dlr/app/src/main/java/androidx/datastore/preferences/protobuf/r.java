package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p<?> f7769a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p<?> f7770b = c();

    static p<?> a() {
        p<?> pVar = f7770b;
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static p<?> b() {
        return f7769a;
    }

    private static p<?> c() {
        if (c1.f7611d) {
            return null;
        }
        try {
            return (p) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
