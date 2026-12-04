package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* JADX INFO: compiled from: CutoutDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class c extends p043p5.g {
    private final RectF A;
    private final Paint z;

    c() {
        this(null);
    }

    private void q0() {
        this.z.setStyle(Paint.Style.FILL_AND_STROKE);
        this.z.setColor(-1);
        this.z.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    boolean m0() {
        return !this.A.isEmpty();
    }

    void n0() {
        o0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void o0(float f, float f2, float f3, float f4) {
        RectF rectF = this.A;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }

    void p0(RectF rectF) {
        o0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // p043p5.g
    protected void r(Canvas canvas) {
        if (this.A.isEmpty()) {
            super.r(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.A);
        super.r(canvas);
        canvas.restore();
    }

    c(p043p5.k kVar) {
        super(kVar == null ? new p043p5.k() : kVar);
        this.z = new Paint(1);
        q0();
        this.A = new RectF();
    }
}
