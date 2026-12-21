package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p171n.C4617t;
import p183o.k;
import p300x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f16653b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f16654a;

    public TorchFlashRequiredFor3aUpdateQuirk(k kVar) {
        this.f16654a = kVar;
    }

    private static boolean c(k kVar) {
        return d() && g(kVar);
    }

    private static boolean d() {
        Iterator<String> it = f16653b.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean e(k kVar) {
        return C4617t.E(kVar, 5) == 5;
    }

    private static boolean g(k kVar) {
        return ((Integer) kVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    static boolean h(k kVar) {
        return c(kVar);
    }

    public boolean f() {
        return !e(this.f16654a);
    }
}
