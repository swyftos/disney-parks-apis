package com.microblink.blinkcard.view.surface;

import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ IllIIIllII a;

    public b(IllIIIllII illIIIllII) {
        this.a = illIIIllII;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        a.InterfaceC0077a interfaceC0077a = this.a.f;
        if (interfaceC0077a == null) {
            return false;
        }
        interfaceC0077a.b(scaleGestureDetector.getScaleFactor());
        return true;
    }
}
