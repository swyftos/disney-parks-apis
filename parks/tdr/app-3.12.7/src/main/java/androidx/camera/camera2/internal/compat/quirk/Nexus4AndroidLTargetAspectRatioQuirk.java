package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p300x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f16650a = Arrays.asList("NEXUS 4");

    static boolean d() {
        "GOOGLE".equalsIgnoreCase(Build.BRAND);
        return false;
    }

    public int c() {
        return 2;
    }
}
