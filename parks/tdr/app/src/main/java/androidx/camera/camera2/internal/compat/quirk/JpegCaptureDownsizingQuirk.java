package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p070o.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class JpegCaptureDownsizingQuirk implements SoftwareJpegEncodingPreferredQuirk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f7296a = new HashSet(Arrays.asList("redmi note 8 pro"));

    static boolean c(k kVar) {
        return f7296a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) kVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
