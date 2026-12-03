package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p070o.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ImageCaptureFlashNotFireQuirk implements UseTorchAsFlashQuirk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f7288a = Arrays.asList("itel w6004");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f7289b = Arrays.asList("sm-j700f", "sm-j710f");

    static boolean c(k kVar) {
        List<String> list = f7289b;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        return (list.contains(str.toLowerCase(locale)) && ((Integer) kVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) || f7288a.contains(str.toLowerCase(locale));
    }
}
