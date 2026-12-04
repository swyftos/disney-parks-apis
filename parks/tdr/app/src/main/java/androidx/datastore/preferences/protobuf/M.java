package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final K f8706a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final K f8707b = new L();

    static K a() {
        return f8706a;
    }

    static K b() {
        return f8707b;
    }

    private static K c() {
        if (b0.f8741d) {
            return null;
        }
        try {
            return (K) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
