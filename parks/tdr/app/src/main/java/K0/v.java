package K0;

import java.util.HashSet;

/* JADX INFO: compiled from: MediaLibraryInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f2111a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2112b = "media3.common";

    public static synchronized void a(String str) {
        if (f2111a.add(str)) {
            f2112b += ", " + str;
        }
    }

    public static synchronized String b() {
        return f2112b;
    }
}
