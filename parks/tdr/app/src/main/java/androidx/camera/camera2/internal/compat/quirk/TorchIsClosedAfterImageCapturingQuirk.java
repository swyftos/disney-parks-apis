package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class TorchIsClosedAfterImageCapturingQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f7303a = Arrays.asList("mi a1", "mi a2", "mi a2 lite", "redmi 4x", "redmi 5a", "redmi note 5", "redmi note 5 pro", "redmi 6 pro");

    static boolean c() {
        return f7303a.contains(Build.MODEL.toLowerCase(Locale.US));
    }
}
