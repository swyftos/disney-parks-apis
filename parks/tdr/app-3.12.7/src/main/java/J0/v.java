package J0;

import java.util.HashSet;

/* JADX INFO: compiled from: MediaLibraryInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f3666a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3667b = "media3.common";

    public static synchronized void a(String str) {
        if (f3666a.add(str)) {
            f3667b += ", " + str;
        }
    }

    public static synchronized String b() {
        return f3667b;
    }
}
