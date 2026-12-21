package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import p300x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ExtraSupportedOutputSizeQuirk implements g0 {
    private Size[] d() {
        return new Size[]{new Size(1440, 1080), new Size(960, 720)};
    }

    private static boolean e() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    static boolean f() {
        return e();
    }

    public Size[] c(int i10) {
        return (i10 == 34 && e()) ? d() : new Size[0];
    }
}
