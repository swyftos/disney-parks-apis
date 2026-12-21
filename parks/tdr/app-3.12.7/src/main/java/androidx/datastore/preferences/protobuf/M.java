package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final K f18058a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final K f18059b = new L();

    static K a() {
        return f18058a;
    }

    static K b() {
        return f18059b;
    }

    private static K c() {
        if (b0.f18093d) {
            return null;
        }
        try {
            return (K) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
