package xg0;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.Camera1Frame;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class f1 implements Camera.PreviewCallback {
    public long a = 0;
    public final /* synthetic */ g6 b;

    public f1(g6 g6Var) {
        this.b = g6Var;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        Camera1Frame camera1Frame;
        g6 g6Var = this.b;
        e2 e2Var = g6Var.g;
        if (e2Var == null) {
            zg0.e.l(g6Var, "Cannot obtain frame by its buffer because frame pool has been disposed", new Object[0]);
            return;
        }
        b1 b1Var = e2Var.a;
        Camera1Frame camera1Frame2 = null;
        if (b1Var != null) {
            synchronized (b1Var) {
                HashMap map = b1Var.e;
                if (map != null && (camera1Frame = (Camera1Frame) map.get(bArr)) != null) {
                    camera1Frame.c();
                    camera1Frame2 = camera1Frame;
                }
            }
        }
        if (camera1Frame2 == null) {
            zg0.e.a(this.b, "Cannot find frame by its buffer. This is OK if buffered callback is disabled. Otherwise this is an error!", new Object[0]);
            camera1Frame2 = (Camera1Frame) this.b.g.a.a();
            camera1Frame2.a = bArr;
        }
        long j = this.a;
        this.a = 1 + j;
        camera1Frame2.i = j;
        camera1Frame2.e = this.b.b.c.get();
        camera1Frame2.d = this.b.E();
        zg0.e.k(this.b, "Frame {} has arrived from camera", Long.valueOf(camera1Frame2.i));
        k2 k2Var = this.b.c;
        if (k2Var == null || !k2Var.d()) {
            camera1Frame2.b();
        } else {
            this.b.c.g(camera1Frame2);
        }
    }
}
