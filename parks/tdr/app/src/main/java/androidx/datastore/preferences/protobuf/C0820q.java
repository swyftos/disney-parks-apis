package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0820q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC0818o<?> f8869a = new C0819p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC0818o<?> f8870b = c();

    static AbstractC0818o<?> a() {
        AbstractC0818o<?> abstractC0818o = f8870b;
        if (abstractC0818o != null) {
            return abstractC0818o;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC0818o<?> b() {
        return f8869a;
    }

    private static AbstractC0818o<?> c() {
        if (b0.f8741d) {
            return null;
        }
        try {
            return (AbstractC0818o) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
