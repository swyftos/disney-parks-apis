package com.microblink.blinkcard.view.surface;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.microblink.blinkcard.secured.IlllllIIll;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIIlllll extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ lIlIIIIlIl llIIlIlIIl;

    public llIIIlllll(lIlIIIIlIl liliiiilil) {
        this.llIIlIlIIl = liliiiilil;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        float[] fArr = {motionEvent.getX(), motionEvent.getY()};
        Log.d(this, "Camera surface view touch event at location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        float size = View.MeasureSpec.getSize(this.llIIlIlIIl.getMeasuredWidth());
        float size2 = View.MeasureSpec.getSize(this.llIIlIlIIl.getMeasuredHeight());
        fArr[0] = fArr[0] / size;
        fArr[1] = fArr[1] / size2;
        IlllllIIll.IlIllIlIIl(this.llIIlIlIIl.IIlIIIllIl, fArr);
        Log.d(this, "Camera surface view touch event at normalized location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        ICameraView.CameraViewEventListener cameraViewEventListener = this.llIIlIlIIl.lIIIIIllll;
        if (cameraViewEventListener == null) {
            return false;
        }
        cameraViewEventListener.onCameraTapEvent(fArr[0], fArr[1]);
        return true;
    }
}
