package com.microblink.blinkcard.view.surface;

import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ IllIIIllII a;

    public b(IllIIIllII illIIIllII) {
        this.a = illIIIllII;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        a.InterfaceC0166a interfaceC0166a = this.a.f;
        if (interfaceC0166a == null) {
            return false;
        }
        interfaceC0166a.b(scaleGestureDetector.getScaleFactor());
        return true;
    }
}
