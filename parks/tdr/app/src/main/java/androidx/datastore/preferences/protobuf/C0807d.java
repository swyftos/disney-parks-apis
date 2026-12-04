package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0807d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f8748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f8749b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f8750c;

    static {
        f8750c = (f8748a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f8749b;
    }

    static boolean c() {
        if (f8748a) {
            return true;
        }
        return (f8749b == null || f8750c) ? false : true;
    }
}
