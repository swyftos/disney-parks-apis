package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final V f18085a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final V f18086b = new W();

    static V a() {
        return f18085a;
    }

    static V b() {
        return f18086b;
    }

    private static V c() {
        if (b0.f18093d) {
            return null;
        }
        try {
            return (V) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
