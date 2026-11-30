package com.snap.camerakit.internal;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wj extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ xe0 a;
    public final /* synthetic */ gu b;

    public wj(xe0 xe0Var, gu guVar) {
        this.a = xe0Var;
        this.b = guVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        vc0.j(motionEvent, "e");
        this.a.c.b().accept(new hr((int) motionEvent.getX(), (int) motionEvent.getY(), "ActivateIfDeactivatedOnSingleTapAndLongPress", 8));
        ((m9) this.b).a();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        vc0.j(motionEvent, "e");
        this.a.c.b().accept(new hr((int) motionEvent.getX(), (int) motionEvent.getY(), "ActivateIfDeactivatedOnSingleTapAndLongPress", 8));
        ((m9) this.b).a();
        return true;
    }
}
