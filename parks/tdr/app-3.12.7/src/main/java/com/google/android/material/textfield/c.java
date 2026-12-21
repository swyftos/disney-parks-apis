package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* JADX INFO: compiled from: CutoutDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class c extends p189o5.g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final RectF f31540A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Paint f31541z;

    c() {
        this(null);
    }

    private void q0() {
        this.f31541z.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f31541z.setColor(-1);
        this.f31541z.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    boolean m0() {
        return !this.f31540A.isEmpty();
    }

    void n0() {
        o0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void o0(float f10, float f11, float f12, float f13) {
        RectF rectF = this.f31540A;
        if (f10 == rectF.left && f11 == rectF.top && f12 == rectF.right && f13 == rectF.bottom) {
            return;
        }
        rectF.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    void p0(RectF rectF) {
        o0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // p189o5.g
    protected void r(Canvas canvas) {
        if (this.f31540A.isEmpty()) {
            super.r(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.f31540A);
        super.r(canvas);
        canvas.restore();
    }

    c(p189o5.k kVar) {
        super(kVar == null ? new p189o5.k() : kVar);
        this.f31541z = new Paint(1);
        q0();
        this.f31540A = new RectF();
    }
}
