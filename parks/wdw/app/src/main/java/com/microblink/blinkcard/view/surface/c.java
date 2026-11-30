package com.microblink.blinkcard.view.surface;

import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ lIlIIIIlIl a;

    public c(lIlIIIIlIl liliiiilil) {
        this.a = liliiiilil;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        a.InterfaceC0166a interfaceC0166a = this.a.i;
        if (interfaceC0166a == null) {
            return false;
        }
        interfaceC0166a.b(scaleGestureDetector.getScaleFactor());
        return true;
    }
}
