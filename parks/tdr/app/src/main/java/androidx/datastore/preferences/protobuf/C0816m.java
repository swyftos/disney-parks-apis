package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionRegistryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0816m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class<?> f8831a = c();

    public static C0817n a() {
        C0817n c0817nB = b("getEmptyRegistry");
        return c0817nB != null ? c0817nB : C0817n.f8839c;
    }

    private static final C0817n b(String str) {
        Class<?> cls = f8831a;
        if (cls == null) {
            return null;
        }
        try {
            return (C0817n) cls.getDeclaredMethod(str, new Class[0]).invoke(null, new Object[0]);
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
