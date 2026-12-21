package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2280d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f18100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f18101b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f18102c;

    static {
        f18102c = (f18100a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f18101b;
    }

    static boolean c() {
        if (f18100a) {
            return true;
        }
        return (f18101b == null || f18102c) ? false : true;
    }
}
