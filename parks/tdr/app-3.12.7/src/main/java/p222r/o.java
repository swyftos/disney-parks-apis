package p222r;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import androidx.camera.core.impl.w;
import p158m.a;

/* JADX INFO: compiled from: PreviewPixelHDRnet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rational f50923a = new Rational(16, 9);

    private static boolean a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    public static void b(Size size, w.b bVar) {
        if (((PreviewPixelHDRnetQuirk) b.b(PreviewPixelHDRnetQuirk.class)) == null || a(size, f50923a)) {
            return;
        }
        a.C0445a c0445a = new a.C0445a();
        c0445a.f(CaptureRequest.TONEMAP_MODE, 2);
        bVar.g(c0445a.c());
    }
}
