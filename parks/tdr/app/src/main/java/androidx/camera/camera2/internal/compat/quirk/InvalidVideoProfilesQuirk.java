package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class InvalidVideoProfilesQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f7293a = Arrays.asList("pixel 4", "pixel 4a", "pixel 4a (5g)", "pixel 4 xl", "pixel 5", "pixel 5a", "pixel 6", "pixel 6a", "pixel 6 pro", "pixel 7", "pixel 7 pro");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f7294b = Arrays.asList("cph2417", "cph2451");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f7295c = Arrays.asList("cph2437", "cph2525", "pht110");

    private static boolean c() {
        return Build.VERSION.SDK_INT == 33;
    }

    private static boolean d() {
        return e() && c();
    }

    private static boolean e() {
        return f7294b.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    private static boolean f() {
        return g() && c();
    }

    private static boolean g() {
        return f7295c.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    private static boolean h() {
        return o() || m();
    }

    private static boolean i() {
        return j() && h();
    }

    private static boolean j() {
        return f7293a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    private static boolean k() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && o();
    }

    private static boolean l() {
        String str = Build.BRAND;
        if ("redmi".equalsIgnoreCase(str) || "xiaomi".equalsIgnoreCase(str)) {
            return n() || o();
        }
        return false;
    }

    private static boolean m() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a");
    }

    private static boolean n() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1");
    }

    private static boolean o() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a");
    }

    static boolean p() {
        return k() || i() || l() || d() || f();
    }
}
