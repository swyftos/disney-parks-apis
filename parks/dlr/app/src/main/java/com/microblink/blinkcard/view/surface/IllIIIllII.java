package com.microblink.blinkcard.view.surface;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.microblink.blinkcard.view.CameraAspectMode;
import dg0.h6;
import dg0.m2;
import dg0.o4;
import dg0.r4;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class IllIIIllII extends SurfaceView implements a {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public a.InterfaceC0077a f;
    public CameraAspectMode g;
    public float h;
    public h6 i;
    public SurfaceHolder.Callback j;
    public int k;
    public int l;
    public GestureDetector m;
    public ScaleGestureDetector n;
    public final Handler o;

    public IllIIIllII(Context context) {
        super(context);
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 1;
        this.g = CameraAspectMode.ASPECT_FIT;
        this.h = 1.0f;
        this.k = -1;
        this.l = -1;
        this.o = new Handler();
        this.m = new GestureDetector(context, new e(this));
        this.n = new ScaleGestureDetector(context, new b(this));
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public final void a() {
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public final void b(r4 r4Var) {
        this.j = r4Var.d().a();
        getHolder().addCallback(this.j);
        getHolder().setType(3);
        if (r4Var instanceof h6) {
            this.i = (h6) r4Var;
        }
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public final void c(int i, int i2) {
        this.b = i2;
        this.a = i;
        this.o.post(new o4(this));
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public final Rect d(RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        float[] fArr = {f, f2};
        float f3 = rectF.right;
        float[] fArr2 = {f3, f2};
        float f4 = rectF.bottom;
        float[] fArr3 = {f, f4};
        float[] fArr4 = {f3, f4};
        m2.b(this.e, fArr);
        m2.b(this.e, fArr2);
        m2.b(this.e, fArr3);
        m2.b(this.e, fArr4);
        float size = View.MeasureSpec.getSize(getMeasuredWidth());
        float size2 = View.MeasureSpec.getSize(getMeasuredHeight());
        fArr[0] = fArr[0] * size;
        fArr[1] = fArr[1] * size2;
        float size3 = View.MeasureSpec.getSize(getMeasuredWidth());
        float size4 = View.MeasureSpec.getSize(getMeasuredHeight());
        fArr2[0] = fArr2[0] * size3;
        fArr2[1] = fArr2[1] * size4;
        float size5 = View.MeasureSpec.getSize(getMeasuredWidth());
        float size6 = View.MeasureSpec.getSize(getMeasuredHeight());
        fArr3[0] = fArr3[0] * size5;
        fArr3[1] = fArr3[1] * size6;
        float size7 = View.MeasureSpec.getSize(getMeasuredWidth());
        float size8 = View.MeasureSpec.getSize(getMeasuredHeight());
        float f5 = fArr4[0] * size7;
        fArr4[0] = f5;
        fArr4[1] = fArr4[1] * size8;
        int iRound = Math.round(Math.min(fArr[0], Math.min(fArr2[0], Math.min(fArr3[0], f5))));
        int iRound2 = Math.round(Math.min(fArr[1], Math.min(fArr2[1], Math.min(fArr3[1], fArr4[1]))));
        int iRound3 = Math.round(Math.max(fArr[0], Math.max(fArr2[0], Math.max(fArr3[0], fArr4[0]))));
        int iRound4 = Math.round(Math.max(fArr[1], Math.max(fArr2[1], Math.max(fArr3[1], fArr4[1]))));
        if (this.g == CameraAspectMode.ASPECT_FILL) {
            int i = this.l;
            iRound += i;
            iRound3 += i;
            int i2 = this.k;
            iRound2 += i2;
            iRound4 += i2;
        }
        return new Rect(iRound, iRound2, iRound3, iRound4);
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public final void dispose() {
        this.f = null;
        this.i = null;
        this.j = null;
        this.m = null;
        this.n = null;
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public View getView() {
        return this;
    }

    public int getVisibleHeight() {
        return this.d;
    }

    public int getVisibleWidth() {
        return this.c;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.l = i;
        this.k = i2;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i4 = this.a;
        if (i4 == 0 || (i3 = this.b) == 0) {
            setMeasuredDimension(size, size2);
            this.c = size;
            this.d = size2;
            return;
        }
        if (m2.d(getContext())) {
            i4 = this.b;
            i3 = this.a;
            com.microblink.blinkcard.util.b.a(this, "Activity is in portrait mode, preview size used for layouting is {}x{}", Integer.valueOf(i4), Integer.valueOf(i3));
        }
        if (this.g != CameraAspectMode.ASPECT_FIT) {
            com.microblink.blinkcard.util.b.a(this, "Measuring size in ASPECT_FILL mode", new Object[0]);
            int i5 = size * i3;
            int i6 = size2 * i4;
            if (i5 < i6) {
                com.microblink.blinkcard.util.b.a(this, "width*previewHeight ({}*{}) > height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
                size = i6 / i3;
            } else {
                com.microblink.blinkcard.util.b.a(this, "width*previewHeight ({}*{}) <= height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
                size2 = i5 / i4;
            }
            float f = this.h;
            setMeasuredDimension((int) (size * f), (int) (size2 * f));
            return;
        }
        com.microblink.blinkcard.util.b.a(this, "Measuring size in ASPECT_FIT mode", new Object[0]);
        int i7 = size * i3;
        int i8 = size2 * i4;
        if (i7 > i8) {
            com.microblink.blinkcard.util.b.a(this, "width*previewHeight ({}*{}) > height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
            this.c = i8 / i3;
            this.d = size2;
        } else {
            com.microblink.blinkcard.util.b.a(this, "width*previewHeight ({}*{}) <= height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
            this.d = i7 / i4;
            this.c = size;
        }
        float f2 = this.c;
        float f3 = this.h;
        setMeasuredDimension((int) (f2 * f3), (int) (this.d * f3));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f == null) {
            return false;
        }
        return this.m.onTouchEvent(motionEvent) || this.n.onTouchEvent(motionEvent);
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public void setAspectMode(CameraAspectMode cameraAspectMode) {
        this.g = cameraAspectMode;
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public void setCameraViewEventListener(a.InterfaceC0077a interfaceC0077a) {
        this.f = interfaceC0077a;
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public void setDeviceNaturalOrientationLandscape(boolean z) {
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public void setHostActivityOrientation(int i) {
        this.e = i;
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public void setPreviewZoomScale(float f) {
        this.h = f;
        requestLayout();
    }

    @Override // com.microblink.blinkcard.view.surface.a
    public void setRotation(int i) {
        h6 h6Var = this.i;
        if (h6Var != null) {
            h6Var.q(i);
        }
    }
}
