package com.snap.camerakit.internal;

import android.view.MotionEvent;
import com.looksery.sdk.touch.RotateGestureDetector;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mg3 implements RotateGestureDetector.OnRotateGestureListener {
    public final gb2 a;
    public final z61 b;

    public mg3(gb2 gb2Var, z61 z61Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = gb2Var;
        this.b = z61Var;
    }

    public final boolean onRotate(MotionEvent motionEvent, float f, float f2, float f3) {
        vc0.j(motionEvent, "event");
        float[] fArrNormalizePosition = this.b.normalizePosition(null, f2, f3);
        gb2 gb2Var = this.a;
        f63 f63Var = new f63(1, f, fArrNormalizePosition);
        gb2Var.getClass();
        gb2Var.b(f63Var);
        return true;
    }

    public final boolean onRotateBegin(MotionEvent motionEvent, float f, float f2, float f3) {
        vc0.j(motionEvent, "event");
        float[] fArrNormalizePosition = this.b.normalizePosition(null, f2, f3);
        gb2 gb2Var = this.a;
        f63 f63Var = new f63(0, f, fArrNormalizePosition);
        gb2Var.getClass();
        gb2Var.b(f63Var);
        return true;
    }

    public final boolean onRotateEnd(MotionEvent motionEvent, float f, float f2, float f3) {
        vc0.j(motionEvent, "event");
        float[] fArrNormalizePosition = this.b.normalizePosition(null, f2, f3);
        gb2 gb2Var = this.a;
        f63 f63Var = new f63(2, f, fArrNormalizePosition);
        gb2Var.getClass();
        gb2Var.b(f63Var);
        return true;
    }
}
