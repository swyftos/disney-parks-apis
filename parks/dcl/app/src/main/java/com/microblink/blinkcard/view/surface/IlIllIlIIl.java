package com.microblink.blinkcard.view.surface;

import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IlIllIlIIl extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ IllIIIllII llIIlIlIIl;

    public IlIllIlIIl(IllIIIllII illIIIllII) {
        this.llIIlIlIIl = illIIIllII;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        ICameraView.CameraViewEventListener cameraViewEventListener = this.llIIlIlIIl.lIlIIIIlIl;
        if (cameraViewEventListener == null) {
            return false;
        }
        cameraViewEventListener.onCameraPinchEvent(scaleGestureDetector.getScaleFactor());
        return true;
    }
}
