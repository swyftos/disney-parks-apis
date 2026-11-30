package com.snap.camerakit.internal;

import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hs5 implements ScaleGestureDetector.OnScaleGestureListener {
    public final gb2 a;
    public final z61 b;
    public final q32 c;
    public float d;

    public hs5(gb2 gb2Var, z61 z61Var, q32 q32Var) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(q32Var, "fallbackGestureHandler");
        this.a = gb2Var;
        this.b = z61Var;
        this.c = q32Var;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        vc0.j(scaleGestureDetector, "detector");
        this.d = scaleGestureDetector.getScaleFactor() * this.d;
        float[] fArrNormalizePosition = this.b.normalizePosition(null, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        float f = fArrNormalizePosition[0];
        float f2 = fArrNormalizePosition[1];
        if (!z35.a(this.a, f, f2, 8)) {
            q32 q32Var = this.c;
            scaleGestureDetector.getScaleFactor();
            scaleGestureDetector.getCurrentSpan();
            q32Var.getClass();
        }
        gb2 gb2Var = this.a;
        ny4 ny4Var = new ny4(this, f, f2);
        gb2Var.getClass();
        gb2Var.b(ny4Var);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        vc0.j(scaleGestureDetector, "detector");
        this.d = 1.0f;
        float[] fArrNormalizePosition = this.b.normalizePosition(null, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        float f = fArrNormalizePosition[0];
        float f2 = fArrNormalizePosition[1];
        if (!z35.a(this.a, f, f2, 8)) {
            q32 q32Var = this.c;
            scaleGestureDetector.getFocusX();
            scaleGestureDetector.getFocusY();
            scaleGestureDetector.getCurrentSpan();
            q32Var.getClass();
        }
        gb2 gb2Var = this.a;
        m85 m85Var = new m85(this, f, f2);
        gb2Var.getClass();
        gb2Var.b(m85Var);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        vc0.j(scaleGestureDetector, "detector");
        float[] fArrNormalizePosition = this.b.normalizePosition(null, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        float f = fArrNormalizePosition[0];
        float f2 = fArrNormalizePosition[1];
        if (!z35.a(this.a, f, f2, 8)) {
            this.c.getClass();
        }
        gb2 gb2Var = this.a;
        ni5 ni5Var = new ni5(this, f, f2);
        gb2Var.getClass();
        gb2Var.b(ni5Var);
    }
}
