package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.Quirk;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements Quirk {
    private static final List<String> DEVICE_MODELS = Arrays.asList("NEXUS 4");

    static boolean load() {
        "GOOGLE".equals(Build.BRAND.toUpperCase());
        return false;
    }

    public int getCorrectedAspectRatio() {
        return 2;
    }
}
