package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ImageCapturePixelHDRPlusQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f7290a = Arrays.asList("Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL");

    static boolean c() {
        return f7290a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER);
    }
}
