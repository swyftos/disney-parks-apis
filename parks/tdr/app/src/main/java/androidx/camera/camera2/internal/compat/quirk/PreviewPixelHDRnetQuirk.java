package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class PreviewPixelHDRnetQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f7299a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    static boolean c() {
        return "Google".equals(Build.MANUFACTURER) && f7299a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
