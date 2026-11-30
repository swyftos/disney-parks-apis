package lh0;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.Camera1Frame;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements Camera.PreviewCallback {
    public long a = 0;
    public final /* synthetic */ h6 b;

    public f1(h6 h6Var) {
        this.b = h6Var;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        Camera1Frame camera1Frame;
        h6 h6Var = this.b;
        f2 f2Var = h6Var.g;
        if (f2Var == null) {
            com.microblink.blinkcard.util.b.l(h6Var, "Cannot obtain frame by its buffer because frame pool has been disposed", new Object[0]);
            return;
        }
        b1 b1Var = f2Var.a;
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
            com.microblink.blinkcard.util.b.a(this.b, "Cannot find frame by its buffer. This is OK if buffered callback is disabled. Otherwise this is an error!", new Object[0]);
            camera1Frame2 = (Camera1Frame) this.b.g.a.a();
            camera1Frame2.a = bArr;
        }
        long j = this.a;
        this.a = 1 + j;
        camera1Frame2.i = j;
        camera1Frame2.e = this.b.b.c.get();
        camera1Frame2.d = this.b.E();
        com.microblink.blinkcard.util.b.k(this.b, "Frame {} has arrived from camera", Long.valueOf(camera1Frame2.i));
        l2 l2Var = this.b.c;
        if (l2Var == null || !l2Var.d()) {
            camera1Frame2.b();
        } else {
            this.b.c.f(camera1Frame2);
        }
    }
}
