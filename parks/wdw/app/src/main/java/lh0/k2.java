package lh0;

import android.media.Image;
import android.media.ImageReader;

/* JADX INFO: loaded from: classes3.dex */
public final class k2 implements ImageReader.OnImageAvailableListener {
    public final /* synthetic */ k3 a;

    public k2(k3 k3Var) {
        this.a = k3Var;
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
                com.microblink.blinkcard.util.b.k(this, "[acquire] Active images: {}", Integer.valueOf(this.a.e.incrementAndGet()));
                if (!this.a.d.d()) {
                    this.a.i.a(imageAcquireNextImage);
                    return;
                }
                final r1 r1Var = (r1) this.a.c.a.a();
                k3 k3Var = this.a;
                u uVar = k3Var.i;
                r1Var.a = imageAcquireNextImage;
                r1Var.c = uVar;
                r1Var.d = k3Var.d.a();
                r1Var.e = this.a.d.b();
                k3 k3Var2 = this.a;
                long j = k3Var2.g;
                k3Var2.g = 1 + j;
                r1Var.j = j;
                k3Var2.b.b(new Runnable() { // from class: lh0.j2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a(r1Var);
                    }
                });
            } catch (Exception e) {
                e = e;
                com.microblink.blinkcard.util.b.c(this, e, "Failed to acquire latest image!", new Object[0]);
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
