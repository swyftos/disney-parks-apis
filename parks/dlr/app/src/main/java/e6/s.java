package e6;

import java.util.HashSet;

/* JADX INFO: loaded from: classes13.dex */
public final class s {
    private static final HashSet<String> a = new HashSet<>();
    private static String b = "media3.common";

    public static synchronized void a(String str) {
        if (a.add(str)) {
            b += ", " + str;
        }
    }

    public static synchronized String b() {
        return b;
    }
}
