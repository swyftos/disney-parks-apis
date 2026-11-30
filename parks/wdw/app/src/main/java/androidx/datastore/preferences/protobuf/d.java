package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f7431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f7432b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f7433c;

    static {
        f7433c = (f7431a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f7432b;
    }

    static boolean c() {
        if (f7431a) {
            return true;
        }
        return (f7432b == null || f7433c) ? false : true;
    }
}
