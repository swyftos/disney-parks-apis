package com.microblink.blinkcard.view.surface;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import dg0.m2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class d extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ lIlIIIIlIl a;

    public d(lIlIIIIlIl liliiiilil) {
        this.a = liliiiilil;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        float[] fArr = {motionEvent.getX(), motionEvent.getY()};
        com.microblink.blinkcard.util.b.a(this, "Camera surface view touch event at location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        float size = View.MeasureSpec.getSize(this.a.getMeasuredWidth());
        float size2 = View.MeasureSpec.getSize(this.a.getMeasuredHeight());
        fArr[0] = fArr[0] / size;
        fArr[1] = fArr[1] / size2;
        m2.a(this.a.h, fArr);
        com.microblink.blinkcard.util.b.a(this, "Camera surface view touch event at normalized location: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        a.InterfaceC0077a interfaceC0077a = this.a.i;
        if (interfaceC0077a == null) {
            return false;
        }
        interfaceC0077a.a(fArr[0], fArr[1]);
        return true;
    }
}
