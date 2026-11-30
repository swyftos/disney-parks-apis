package x5;

import java.util.HashSet;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f23324a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f23325b = "media3.common";

    public static synchronized void a(String str) {
        if (f23324a.add(str)) {
            f23325b += ", " + str;
        }
    }

    public static synchronized String b() {
        return f23325b;
    }
}
