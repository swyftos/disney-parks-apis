package com.snap.camerakit.internal;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k02 extends GestureDetector.SimpleOnGestureListener {
    public final gb2 a;
    public final z61 b;
    public final q32 c;

    public k02(gb2 gb2Var, z61 z61Var, q32 q32Var) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(q32Var, "fallbackGestureHandler");
        this.a = gb2Var;
        this.b = z61Var;
        this.c = q32Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        vc0.j(motionEvent, "e");
        float[] fArrNormalizePosition = this.b.normalizePosition(null, motionEvent.getX(), motionEvent.getY());
        float f = fArrNormalizePosition[0];
        float f2 = fArrNormalizePosition[1];
        gb2 gb2Var = this.a;
        hg1 hg1Var = new hg1(f, f2);
        gb2Var.getClass();
        gb2Var.b(hg1Var);
        if (!z35.a(this.a, f, f2, 4)) {
            q32 q32Var = this.c;
            motionEvent.getX();
            motionEvent.getY();
            q32Var.getClass();
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        vc0.j(motionEvent, "e");
        float[] fArrNormalizePosition = this.b.normalizePosition(null, motionEvent.getX(), motionEvent.getY());
        float f = fArrNormalizePosition[0];
        float f2 = fArrNormalizePosition[1];
        gb2 gb2Var = this.a;
        kq1 kq1Var = new kq1(f, f2);
        gb2Var.getClass();
        gb2Var.b(kq1Var);
        if (!z35.a(this.a, f, f2, 2)) {
            this.c.b(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }
}
