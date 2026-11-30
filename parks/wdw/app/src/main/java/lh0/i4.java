package lh0;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes3.dex */
public final class i4 implements Camera.PictureCallback {
    public long a = 3000000;
    public final /* synthetic */ h6 b;

    public i4(h6 h6Var) {
        this.b = h6Var;
    }

    public final void a(u3 u3Var) {
        s5 s5Var = this.b.n;
        if (s5Var != null) {
            s5Var.f();
            s5Var.d();
        }
        this.b.f = true;
        this.b.y = 1;
        l2 l2Var = this.b.c;
        if (l2Var != null) {
            l2Var.e(u3Var);
        }
        u3Var.b();
    }

    @Override // android.hardware.Camera.PictureCallback
    public final void onPictureTaken(byte[] bArr, Camera camera) {
        com.microblink.blinkcard.util.b.g(this, "on picture taken", new Object[0]);
        if (bArr == null) {
            this.b.y = 1;
            return;
        }
        this.b.f = false;
        this.b.a.stopPreview();
        Camera.Size pictureSize = camera.getParameters().getPictureSize();
        final u3 u3Var = new u3(pictureSize.width, pictureSize.height);
        u3Var.d = true;
        u3Var.e = false;
        u3Var.a = bArr;
        long j = this.a;
        this.a = 1 + j;
        u3Var.i = j;
        try {
            h6 h6Var = this.b;
            h6Var.a.setPreviewCallbackWithBuffer(h6Var.A);
            this.b.a.startPreview();
            x4 x4Var = this.b.s;
            Runnable runnable = new Runnable() { // from class: lh0.h4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(u3Var);
                }
            };
            long j2 = this.b.d.c;
            x4Var.e();
            if (x4Var.e.get()) {
                com.microblink.blinkcard.util.b.l(x4Var, "Processing queue {} is exiting, unable to post job to it", x4Var.d);
            } else {
                x4Var.a.postDelayed(runnable, j2);
            }
        } catch (RuntimeException e) {
            com.microblink.blinkcard.util.b.c(this, e, "Unable to restart camera preview", new Object[0]);
        }
    }
}
