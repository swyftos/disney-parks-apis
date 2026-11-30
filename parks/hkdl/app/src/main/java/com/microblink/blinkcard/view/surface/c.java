package com.microblink.blinkcard.view.surface;

import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ lIlIIIIlIl a;

    public c(lIlIIIIlIl liliiiilil) {
        this.a = liliiiilil;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        a.InterfaceC0059a interfaceC0059a = this.a.i;
        if (interfaceC0059a == null) {
            return false;
        }
        interfaceC0059a.b(scaleGestureDetector.getScaleFactor());
        return true;
    }
}
