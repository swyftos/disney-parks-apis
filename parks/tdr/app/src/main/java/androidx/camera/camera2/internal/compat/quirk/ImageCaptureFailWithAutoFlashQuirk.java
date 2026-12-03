package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p070o.k;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ImageCaptureFailWithAutoFlashQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f7286a = Arrays.asList("sm-j700f", "sm-j710f");

    static boolean c(k kVar) {
        return f7286a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) kVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
