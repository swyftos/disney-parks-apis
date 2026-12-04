package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f7298a = Arrays.asList("NEXUS 4");

    static boolean d() {
        "GOOGLE".equalsIgnoreCase(Build.BRAND);
        return false;
    }

    public int c() {
        return 2;
    }
}
