package com.microblink.blinkcard.view.surface;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.microblink.blinkcard.view.CameraAspectMode;
import xg0.l2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class e extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ IllIIIllII a;

    public e(IllIIIllII illIIIllII) {
        this.a = illIIIllII;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        float[] fArr = {motionEvent.getX(), motionEvent.getY()};
        zg0.e.k(this, "Camera surface view touch event at location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        IllIIIllII illIIIllII = this.a;
        if (illIIIllII.g == CameraAspectMode.ASPECT_FILL) {
            fArr[0] = fArr[0] - illIIIllII.l;
            fArr[1] = fArr[1] - illIIIllII.k;
        }
        zg0.e.k(this, "Camera surface view touch event at raw sensor location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        float size = View.MeasureSpec.getSize(this.a.getMeasuredWidth());
        float size2 = View.MeasureSpec.getSize(this.a.getMeasuredHeight());
        fArr[0] = fArr[0] / size;
        fArr[1] = fArr[1] / size2;
        l2.a(this.a.e, fArr);
        zg0.e.k(this, "Camera surface view touch event at normalized location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        a.InterfaceC0059a interfaceC0059a = this.a.f;
        if (interfaceC0059a == null) {
            return false;
        }
        interfaceC0059a.a(fArr[0], fArr[1]);
        return true;
    }
}
