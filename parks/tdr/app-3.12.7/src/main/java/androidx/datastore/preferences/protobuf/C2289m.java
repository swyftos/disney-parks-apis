package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionRegistryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2289m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class<?> f18183a = c();

    public static C2290n a() {
        C2290n c2290nB = b("getEmptyRegistry");
        return c2290nB != null ? c2290nB : C2290n.f18191c;
    }

    private static final C2290n b(String str) {
        Class<?> cls = f18183a;
        if (cls == null) {
            return null;
        }
        try {
            return (C2290n) cls.getDeclaredMethod(str, new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class<?> c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
