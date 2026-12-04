package p084r;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import androidx.camera.core.impl.w;
import p061m.a;

/* JADX INFO: compiled from: PreviewPixelHDRnet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rational f19645a = new Rational(16, 9);

    private static boolean a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    public static void b(Size size, w.b bVar) {
        if (((PreviewPixelHDRnetQuirk) b.b(PreviewPixelHDRnetQuirk.class)) == null || a(size, f19645a)) {
            return;
        }
        a.C0191a c0191a = new a.C0191a();
        c0191a.f(CaptureRequest.TONEMAP_MODE, 2);
        bVar.g(c0191a.c());
    }
}
