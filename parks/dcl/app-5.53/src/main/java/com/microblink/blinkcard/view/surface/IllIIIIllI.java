package com.microblink.blinkcard.view.surface;

import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIIIIllI extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ lIlIIIIlIl llIIlIlIIl;

    public IllIIIIllI(lIlIIIIlIl liliiiilil) {
        this.llIIlIlIIl = liliiiilil;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        ICameraView.CameraViewEventListener cameraViewEventListener = this.llIIlIlIIl.lIIIIIllll;
        if (cameraViewEventListener == null) {
            return false;
        }
        cameraViewEventListener.onCameraPinchEvent(scaleGestureDetector.getScaleFactor());
        return true;
    }
}
