package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ListFieldSchemas.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final D f8686a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final D f8687b = new E();

    static D a() {
        return f8686a;
    }

    static D b() {
        return f8687b;
    }

    private static D c() {
        if (b0.f8741d) {
            return null;
        }
        try {
            return (D) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
