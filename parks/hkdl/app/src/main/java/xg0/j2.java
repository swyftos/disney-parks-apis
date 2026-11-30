package xg0;

import android.media.Image;
import android.media.ImageReader;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j2 implements ImageReader.OnImageAvailableListener {
    public final /* synthetic */ j3 a;

    public j2(j3 j3Var) {
        this.a = j3Var;
    }

    public final /* synthetic */ void a(r1 r1Var) {
        if (this.a.d.d()) {
            this.a.d.e(r1Var);
        } else {
            r1Var.b();
        }
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage;
        try {
            imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                return;
            }
            try {
                zg0.e.k(this, "[acquire] Active images: {}", Integer.valueOf(this.a.e.incrementAndGet()));
                if (!this.a.d.d()) {
                    this.a.i.a(imageAcquireNextImage);
                    return;
                }
                final r1 r1Var = (r1) this.a.c.a.a();
                j3 j3Var = this.a;
                u uVar = j3Var.i;
                r1Var.a = imageAcquireNextImage;
                r1Var.c = uVar;
                r1Var.d = j3Var.d.a();
                r1Var.e = this.a.d.b();
                j3 j3Var2 = this.a;
                long j = j3Var2.g;
                j3Var2.g = 1 + j;
                r1Var.j = j;
                j3Var2.b.b(new Runnable() { // from class: xg0.i2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a(r1Var);
                    }
                });
            } catch (Exception e) {
                e = e;
                zg0.e.c(this, e, "Failed to acquire latest image!", new Object[0]);
                if (imageAcquireNextImage != null) {
                    this.a.i.a(imageAcquireNextImage);
                }
            }
        } catch (Exception e2) {
            e = e2;
            imageAcquireNextImage = null;
        }
    }
}
