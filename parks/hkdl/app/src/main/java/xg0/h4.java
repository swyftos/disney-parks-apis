package xg0;

import android.hardware.Camera;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class h4 implements Camera.PictureCallback {
    public long a = 3000000;
    public final /* synthetic */ g6 b;

    public h4(g6 g6Var) {
        this.b = g6Var;
    }

    public final void a(t3 t3Var) {
        r5 r5Var = this.b.n;
        if (r5Var != null) {
            r5Var.f();
            r5Var.d();
        }
        this.b.f = true;
        this.b.y = 1;
        k2 k2Var = this.b.c;
        if (k2Var != null) {
            k2Var.f(t3Var);
        }
        t3Var.b();
    }

    @Override // android.hardware.Camera.PictureCallback
    public final void onPictureTaken(byte[] bArr, Camera camera) {
        zg0.e.g(this, "on picture taken", new Object[0]);
        if (bArr == null) {
            this.b.y = 1;
            return;
        }
        this.b.f = false;
        this.b.a.stopPreview();
        Camera.Size pictureSize = camera.getParameters().getPictureSize();
        final t3 t3Var = new t3(pictureSize.width, pictureSize.height);
        t3Var.d = true;
        t3Var.e = false;
        t3Var.a = bArr;
        long j = this.a;
        this.a = 1 + j;
        t3Var.i = j;
        try {
            g6 g6Var = this.b;
            g6Var.a.setPreviewCallbackWithBuffer(g6Var.A);
            this.b.a.startPreview();
            w4 w4Var = this.b.s;
            Runnable runnable = new Runnable() { // from class: xg0.g4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(t3Var);
                }
            };
            long j2 = this.b.d.c;
            w4Var.e();
            if (w4Var.e.get()) {
                zg0.e.l(w4Var, "Processing queue {} is exiting, unable to post job to it", w4Var.d);
            } else {
                w4Var.a.postDelayed(runnable, j2);
            }
        } catch (RuntimeException e) {
            zg0.e.c(this, e, "Unable to restart camera preview", new Object[0]);
        }
    }
}
