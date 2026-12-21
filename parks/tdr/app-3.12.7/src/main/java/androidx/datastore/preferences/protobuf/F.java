package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ListFieldSchemas.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final D f18038a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final D f18039b = new E();

    static D a() {
        return f18038a;
    }

    static D b() {
        return f18039b;
    }

    private static D c() {
        if (b0.f18093d) {
            return null;
        }
        try {
            return (D) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
