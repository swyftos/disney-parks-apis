package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.Camera1Frame;
import com.microblink.blinkcard.util.Log;
import java.util.HashMap;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIIlllIIl implements Camera.PreviewCallback {
    public final /* synthetic */ lllllIlIll IlIllIlIIl;
    public long llIIlIlIIl = 0;

    public IlIIlllIIl(lllllIlIll lllllilill) {
        this.IlIllIlIIl = lllllilill;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        Camera1Frame camera1Frame;
        lllllIlIll lllllilill = this.IlIllIlIIl;
        IlllIIIllI illlIIIllI = lllllilill.llIIlIIlll;
        if (illlIIIllI == null) {
            Log.w(lllllilill, "Cannot obtain frame by its buffer because frame pool has been disposed", new Object[0]);
            return;
        }
        IlIIlIIIII ilIIlIIIII = illlIIIllI.llIIlIlIIl;
        Camera1Frame camera1Frame2 = null;
        if (ilIIlIIIII != null) {
            synchronized (ilIIlIIIII) {
                HashMap map = ilIIlIIIII.IllIIIIllI;
                if (map != null && (camera1Frame = (Camera1Frame) map.get(bArr)) != null) {
                    camera1Frame.IllIIIllII();
                    camera1Frame2 = camera1Frame;
                }
            }
        }
        if (camera1Frame2 == null) {
            Log.d(this.IlIllIlIIl, "Cannot find frame by its buffer. This is OK if buffered callback is disabled. Otherwise this is an error!", new Object[0]);
            camera1Frame2 = (Camera1Frame) this.IlIllIlIIl.llIIlIIlll.llIIlIlIIl.llIIlIlIIl();
            camera1Frame2.llIIlIlIIl = bArr;
        }
        long j = this.llIIlIlIIl;
        this.llIIlIlIIl = 1 + j;
        camera1Frame2.lIIIIIllll = j;
        camera1Frame2.IllIIIIllI = this.IlIllIlIIl.IlIllIlIIl.IllIIIllII.get();
        camera1Frame2.llIIIlllll = this.IlIllIlIIl.llIIlIlIIl();
        Log.v(this.IlIllIlIIl, "Frame {} has arrived from camera", Long.valueOf(camera1Frame2.lIIIIIllll));
        IlllllIIIl illlllIIIl = this.IlIllIlIIl.IllIIIllII;
        if (illlllIIIl == null || !illlllIIIl.canReceiveFrame()) {
            camera1Frame2.IlIllIlIIl();
        } else {
            this.IlIllIlIIl.IllIIIllII.onCameraFrame(camera1Frame2);
        }
    }
}
