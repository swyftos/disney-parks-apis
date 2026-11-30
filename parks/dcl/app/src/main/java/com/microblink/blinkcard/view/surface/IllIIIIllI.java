package com.microblink.blinkcard.view.surface;

import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
