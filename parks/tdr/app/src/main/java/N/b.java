package N;

import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
import p098u.O;
import p112x.S;

/* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageWriter f3036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S f3037c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Surface f3039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f3041g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3035a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3038d = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f3042h = -1;

    /* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    static final class a {
        static void a(Image image, long j5) {
            image.setTimestamp(j5);
        }
    }

    /* JADX INFO: renamed from: N.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    static final class C0032b {
        static void a(ImageWriter imageWriter) {
            imageWriter.close();
        }

        static ImageWriter b(Surface surface, int i5, int i6) {
            return ImageWriter.newInstance(surface, i5, i6);
        }

        static void c(ImageWriter imageWriter, Image image) {
            imageWriter.queueInputImage(image);
        }
    }

    public b(Surface surface, Size size, boolean z4) {
        this.f3041g = z4;
        boolean z5 = androidx.camera.extensions.internal.compat.quirk.a.b(CaptureOutputSurfaceOccupiedQuirk.class) != null || z4;
        this.f3040f = z5;
        if (!z5) {
            this.f3039e = surface;
            this.f3037c = null;
            this.f3036b = null;
        } else {
            O.a("CaptureOutputSurface", "Enabling intermediate surface");
            S sA = o.a(size.getWidth(), size.getHeight(), 35, 2);
            this.f3037c = sA;
            this.f3039e = sA.a();
            this.f3036b = C0032b.b(surface, 2, 35);
            sA.f(new S.a() { // from class: N.a
                @Override // x.S.a
                public final void a(S s5) {
                    b.a(this.f3034a, s5);
                }
            }, p122z.a.a());
        }
    }

    public static /* synthetic */ void a(b bVar, S s5) {
        Image imageQ0;
        synchronized (bVar.f3035a) {
            try {
                if (bVar.f3038d) {
                    return;
                }
                n nVarI = s5.i();
                if (nVarI != null && (imageQ0 = nVarI.Q0()) != null) {
                    if (bVar.f3041g) {
                        long j5 = bVar.f3042h;
                        if (j5 != -1) {
                            a.a(imageQ0, j5);
                        }
                    }
                    C0032b.c(bVar.f3036b, imageQ0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this.f3035a) {
            try {
                this.f3038d = true;
                if (this.f3040f) {
                    this.f3037c.e();
                    this.f3037c.close();
                    C0032b.a(this.f3036b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Surface c() {
        return this.f3039e;
    }

    public void d(long j5) {
        if (this.f3041g) {
            this.f3042h = j5;
        }
    }
}
