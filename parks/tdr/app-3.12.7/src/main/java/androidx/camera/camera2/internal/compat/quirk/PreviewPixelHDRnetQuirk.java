package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p300x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class PreviewPixelHDRnetQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f16651a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    static boolean c() {
        return "Google".equals(Build.MANUFACTURER) && f16651a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
