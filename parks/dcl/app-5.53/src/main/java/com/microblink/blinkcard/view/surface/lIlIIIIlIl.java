package com.microblink.blinkcard.view.surface;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.View;
import com.microblink.blinkcard.secured.IIIlIIlIll;
import com.microblink.blinkcard.secured.IIlIlIIlll;
import com.microblink.blinkcard.secured.IIllIllIII;
import com.microblink.blinkcard.secured.IlllllIIll;
import com.microblink.blinkcard.secured.llIlIIIIIl;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.CameraAspectMode;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIlIIIIlIl extends TextureView implements ICameraView {
    public int IIlIIIllIl;
    public int IlIllIlIIl;
    public int IlIllIlllI;
    public final GestureDetector IlIlllllII;
    public float IllIIIIllI;
    public int IllIIIllII;
    public boolean IllIIlIIII;
    public final Handler lIIIIIlIlI;
    public ICameraView.CameraViewEventListener lIIIIIllll;
    public int lIlIIIIlIl;
    public CameraAspectMode llIIIlllll;
    public final ScaleGestureDetector llIIlIIIll;
    public int llIIlIIlll;
    public int llIIlIlIIl;
    public int lllIIIlIlI;
    public boolean lllIlIlIIl;

    public lIlIIIIlIl(Context context) {
        super(context);
        this.llIIlIlIIl = 0;
        this.IlIllIlIIl = 0;
        this.IllIIIllII = 0;
        this.llIIIlllll = CameraAspectMode.ASPECT_FIT;
        this.IllIIIIllI = 1.0f;
        this.lIlIIIIlIl = 0;
        this.llIIlIIlll = 0;
        this.IIlIIIllIl = 1;
        this.lllIIIlIlI = -1;
        this.IlIllIlllI = -1;
        this.lllIlIlIIl = false;
        this.IllIIlIIII = false;
        this.lIIIIIlIlI = new Handler();
        this.IlIlllllII = new GestureDetector(context, new llIIIlllll(this));
        this.llIIlIIIll = new ScaleGestureDetector(context, new IllIIIIllI(this));
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final Rect convertRectangleToActualRect(RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        float[] fArr = {f, f2};
        float f3 = rectF.right;
        float[] fArr2 = {f3, f2};
        float f4 = rectF.bottom;
        float[] fArr3 = {f, f4};
        float[] fArr4 = {f3, f4};
        IlllllIIll.llIIlIlIIl(this.IIlIIIllIl, fArr);
        IlllllIIll.llIIlIlIIl(this.IIlIIIllIl, fArr2);
        IlllllIIll.llIIlIlIIl(this.IIlIIIllIl, fArr3);
        IlllllIIll.llIIlIlIIl(this.IIlIIIllIl, fArr4);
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
        if (this.llIIIlllll == CameraAspectMode.ASPECT_FILL) {
            int i = this.IlIllIlllI;
            iRound += i;
            iRound3 += i;
            int i2 = this.lllIIIlIlI;
            iRound2 += i2;
            iRound4 += i2;
        }
        return new Rect(iRound, iRound2, iRound3, iRound4);
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final void dispose() {
        this.lIIIIIllll = null;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public View getView() {
        return this;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public int getVisibleHeight() {
        return this.llIIlIIlll;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public int getVisibleWidth() {
        return this.lIlIIIIlIl;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final void installCallback(llIlIIIIIl lliliiiiil) {
        setSurfaceTextureListener(lliliiiiil.IllIIIIllI().IlIllIlIIl());
        this.lllIlIlIIl = lliliiiiil instanceof IIlIlIIlll;
    }

    public final void llIIlIlIIl() {
        int size = View.MeasureSpec.getSize(getMeasuredWidth());
        int size2 = View.MeasureSpec.getSize(getMeasuredHeight());
        if (this.IlIllIlIIl <= 0 || this.IllIIIllII <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        float f = size;
        float f2 = size2;
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        if (!this.lllIlIlIIl || this.IllIIlIIII) {
            if (IlllllIIll.llIIlIlIIl(getContext())) {
                matrix.postScale(f2 / f, f / f2, fCenterX, fCenterY);
            }
            matrix.postRotate(this.llIIlIlIIl, fCenterX, fCenterY);
        } else {
            if (!IlllllIIll.llIIlIlIIl(getContext())) {
                matrix.postScale(f2 / f, f / f2, fCenterX, fCenterY);
            }
            matrix.postRotate(this.llIIlIlIIl - 90, fCenterX, fCenterY);
        }
        setTransform(matrix);
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isHardwareAccelerated()) {
            throw new RuntimeException("Camera texture view works only on hardware accelerated windows!");
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.IlIllIlllI = i;
        this.lllIIIlIlI = i2;
        llIIlIlIIl();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i4 = this.IlIllIlIIl;
        if (i4 == 0 || (i3 = this.IllIIIllII) == 0) {
            setMeasuredDimension(size, size2);
            this.lIlIIIIlIl = size;
            this.llIIlIIlll = size2;
            return;
        }
        if (IlllllIIll.llIIlIlIIl(getContext())) {
            i4 = this.IllIIIllII;
            i3 = this.IlIllIlIIl;
            Log.d(this, "Activity is in portrait mode, preview size used for layouting is {}x{}", Integer.valueOf(i4), Integer.valueOf(i3));
        }
        if (this.llIIIlllll != CameraAspectMode.ASPECT_FIT) {
            Log.d(this, "Measuring size in ASPECT_FILL mode", new Object[0]);
            int i5 = size * i3;
            int i6 = size2 * i4;
            if (i5 < i6) {
                Log.d(this, "width*previewHeight ({}*{}) > height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
                size = i6 / i3;
            } else {
                Log.d(this, "width*previewHeight ({}*{}) <= height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
                size2 = i5 / i4;
            }
            Log.d(this, "Measured dimension: {}x{}", Integer.valueOf(size), Integer.valueOf(size2));
            float f = this.IllIIIIllI;
            setMeasuredDimension((int) (size * f), (int) (size2 * f));
            return;
        }
        Log.d(this, "Measuring size in ASPECT_FIT mode", new Object[0]);
        int i7 = size * i3;
        int i8 = size2 * i4;
        if (i7 > i8) {
            Log.d(this, "width*previewHeight ({}*{}) > height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
            this.lIlIIIIlIl = i8 / i3;
            this.llIIlIIlll = size2;
        } else {
            Log.d(this, "width*previewHeight ({}*{}) <= height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
            this.llIIlIIlll = i7 / i4;
            this.lIlIIIIlIl = size;
        }
        Log.d(this, "Measured dimension: {}x{}", Integer.valueOf(this.lIlIIIIlIl), Integer.valueOf(this.llIIlIIlll));
        float f2 = this.lIlIIIIlIl;
        float f3 = this.IllIIIIllI;
        setMeasuredDimension((int) (f2 * f3), (int) (this.llIIlIIlll * f3));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.lIIIIIllll == null) {
            return false;
        }
        return this.IlIlllllII.onTouchEvent(motionEvent) || this.llIIlIIIll.onTouchEvent(motionEvent);
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final void removeCallback() {
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setAspectMode(CameraAspectMode cameraAspectMode) {
        this.llIIIlllll = cameraAspectMode;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setCameraViewEventListener(ICameraView.CameraViewEventListener cameraViewEventListener) {
        this.lIIIIIllll = cameraViewEventListener;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setDeviceNaturalOrientationLandscape(boolean z) {
        this.IllIIlIIII = z;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setHostActivityOrientation(int i) {
        this.IIlIIIllIl = i;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final void setPreviewSize(int i, int i2) {
        this.IllIIIllII = i2;
        this.IlIllIlIIl = i;
        this.lIIIIIlIlI.post(new IIIlIIlIll(this));
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setPreviewZoomScale(float f) {
        this.IllIIIIllI = f;
        requestLayout();
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setRotation(int i) {
        this.llIIlIlIIl = i;
        if (this.IllIIIllII <= 0 || this.IlIllIlIIl <= 0) {
            return;
        }
        this.lIIIIIlIlI.post(new IIllIllIII(this));
    }
}
