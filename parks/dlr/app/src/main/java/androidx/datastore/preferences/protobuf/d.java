package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f7614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f7615b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f7616c;

    static {
        f7616c = (f7614a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f7615b;
    }

    static boolean c() {
        if (f7614a) {
            return true;
        }
        return (f7615b == null || f7616c) ? false : true;
    }
}
