package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2293q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC2291o<?> f18221a = new C2292p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC2291o<?> f18222b = c();

    static AbstractC2291o<?> a() {
        AbstractC2291o<?> abstractC2291o = f18222b;
        if (abstractC2291o != null) {
            return abstractC2291o;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC2291o<?> b() {
        return f18221a;
    }

    private static AbstractC2291o<?> c() {
        if (b0.f18093d) {
            return null;
        }
        try {
            return (AbstractC2291o) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
