package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p300x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ImageCapturePixelHDRPlusQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f16642a = Arrays.asList("Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL");

    static boolean c() {
        return f16642a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER);
    }
}
