package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ZslDisablerQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f7304a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f7305b = Arrays.asList("MI 8");

    private static boolean c(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean d() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && c(f7304a);
    }

    private static boolean e() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && c(f7305b);
    }

    static boolean f() {
        return d() || e();
    }
}
