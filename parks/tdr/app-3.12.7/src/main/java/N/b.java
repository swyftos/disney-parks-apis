package N;

import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
import p261u.O;
import p300x.S;

/* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageWriter f8908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S f8909c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Surface f8911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f8912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f8913g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8907a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8910d = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f8914h = -1;

    /* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    static final class a {
        static void a(Image image, long j10) {
            image.setTimestamp(j10);
        }
    }

    /* JADX INFO: renamed from: N.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    static final class C0087b {
        static void a(ImageWriter imageWriter) {
            imageWriter.close();
        }

        static ImageWriter b(Surface surface, int i10, int i11) {
            return ImageWriter.newInstance(surface, i10, i11);
        }

        static void c(ImageWriter imageWriter, Image image) {
            imageWriter.queueInputImage(image);
        }
    }

    public b(Surface surface, Size size, boolean z10) {
        this.f8913g = z10;
        boolean z11 = androidx.camera.extensions.internal.compat.quirk.a.b(CaptureOutputSurfaceOccupiedQuirk.class) != null || z10;
        this.f8912f = z11;
        if (!z11) {
            this.f8911e = surface;
            this.f8909c = null;
            this.f8908b = null;
        } else {
            O.a("CaptureOutputSurface", "Enabling intermediate surface");
            S sA = o.a(size.getWidth(), size.getHeight(), 35, 2);
            this.f8909c = sA;
            this.f8911e = sA.a();
            this.f8908b = C0087b.b(surface, 2, 35);
            sA.f(new S.a() { // from class: N.a
                @Override // x.S.a
                public final void a(S s10) {
                    b.a(this.f8906a, s10);
                }
            }, p326z.a.a());
        }
    }

    public static /* synthetic */ void a(b bVar, S s10) {
        Image imageQ0;
        synchronized (bVar.f8907a) {
            try {
                if (bVar.f8910d) {
                    return;
                }
                n nVarI = s10.i();
                if (nVarI != null && (imageQ0 = nVarI.Q0()) != null) {
                    if (bVar.f8913g) {
                        long j10 = bVar.f8914h;
                        if (j10 != -1) {
                            a.a(imageQ0, j10);
                        }
                    }
                    C0087b.c(bVar.f8908b, imageQ0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this.f8907a) {
            try {
                this.f8910d = true;
                if (this.f8912f) {
                    this.f8909c.e();
                    this.f8909c.close();
                    C0087b.a(this.f8908b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Surface c() {
        return this.f8911e;
    }

    public void d(long j10) {
        if (this.f8913g) {
            this.f8914h = j10;
        }
    }
}
