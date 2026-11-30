package com.snap.camerakit.internal;

import android.view.MotionEvent;
import com.looksery.sdk.touch.PanGestureDetector;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jc implements PanGestureDetector.OnPanGestureListener {
    public final gb2 a;
    public final z61 b;
    public final q32 c;

    public jc(gb2 gb2Var, z61 z61Var, q32 q32Var) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(q32Var, "fallbackGestureHandler");
        this.a = gb2Var;
        this.b = z61Var;
        this.c = q32Var;
    }

    public final void a(MotionEvent motionEvent, int i, float f, float f2, float f3, float f4) {
        float[] fArrNormalizePosition = this.b.normalizePosition(null, f, f2);
        float[] fArrNormalizePosition2 = this.b.normalizePosition(null, f3, f4);
        int pointerCount = motionEvent.getPointerCount();
        if (!z35.a(this.a, fArrNormalizePosition2[0], fArrNormalizePosition2[1], 16)) {
            this.c.a(motionEvent);
        }
        gb2 gb2Var = this.a;
        q2 q2Var = new q2(i, fArrNormalizePosition, fArrNormalizePosition2, pointerCount);
        gb2Var.getClass();
        gb2Var.b(q2Var);
    }

    public final boolean onPan(MotionEvent motionEvent, float f, float f2, float f3, float f4) {
        vc0.j(motionEvent, "e");
        a(motionEvent, 1, f, f2, f3, f4);
        return true;
    }

    public final boolean onPanBegin(MotionEvent motionEvent, float f, float f2, float f3, float f4) {
        vc0.j(motionEvent, "e");
        a(motionEvent, 0, f, f2, f3, f4);
        return true;
    }

    public final boolean onPanEnd(MotionEvent motionEvent, float f, float f2, float f3, float f4) {
        vc0.j(motionEvent, "e");
        a(motionEvent, 2, f, f2, f3, f4);
        return true;
    }
}
