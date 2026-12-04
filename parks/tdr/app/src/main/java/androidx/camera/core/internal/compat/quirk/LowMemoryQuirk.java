package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class LowMemoryQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f7596a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    static boolean c() {
        return f7596a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
