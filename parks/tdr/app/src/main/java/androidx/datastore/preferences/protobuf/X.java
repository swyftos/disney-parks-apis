package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final V f8733a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final V f8734b = new W();

    static V a() {
        return f8733a;
    }

    static V b() {
        return f8734b;
    }

    private static V c() {
        if (b0.f8741d) {
            return null;
        }
        try {
            return (V) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
