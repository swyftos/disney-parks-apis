package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f7696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f7697b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f7698c;

    static {
        f7698c = (f7696a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f7697b;
    }

    static boolean c() {
        if (f7696a) {
            return true;
        }
        return (f7697b == null || f7698c) ? false : true;
    }
}
