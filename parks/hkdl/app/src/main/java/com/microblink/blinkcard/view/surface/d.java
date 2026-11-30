package com.microblink.blinkcard.view.surface;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import xg0.l2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class d extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ lIlIIIIlIl a;

    public d(lIlIIIIlIl liliiiilil) {
        this.a = liliiiilil;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        float[] fArr = {motionEvent.getX(), motionEvent.getY()};
        zg0.e.a(this, "Camera surface view touch event at location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        float size = View.MeasureSpec.getSize(this.a.getMeasuredWidth());
        float size2 = View.MeasureSpec.getSize(this.a.getMeasuredHeight());
        fArr[0] = fArr[0] / size;
        fArr[1] = fArr[1] / size2;
        l2.a(this.a.h, fArr);
        zg0.e.a(this, "Camera surface view touch event at normalized location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        a.InterfaceC0059a interfaceC0059a = this.a.i;
        if (interfaceC0059a == null) {
            return false;
        }
        interfaceC0059a.a(fArr[0], fArr[1]);
        return true;
    }
}
