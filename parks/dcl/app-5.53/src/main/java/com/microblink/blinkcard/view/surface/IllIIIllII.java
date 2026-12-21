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
import com.microblink.blinkcard.secured.IlllllIIll;
import com.microblink.blinkcard.secured.llIIlllIll;
import com.microblink.blinkcard.secured.llIlIIIIIl;
import com.microblink.blinkcard.secured.lllllIlIll;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.CameraAspectMode;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIIIllII extends SurfaceView implements ICameraView {
    public float IIlIIIllIl;
    public int IlIllIlIIl;
    public int IlIllIlllI;
    public final Handler IlIlllllII;
    public int IllIIIIllI;
    public int IllIIIllII;
    public GestureDetector IllIIlIIII;
    public ScaleGestureDetector lIIIIIlIlI;
    public lllllIlIll lIIIIIllll;
    public ICameraView.CameraViewEventListener lIlIIIIlIl;
    public int llIIIlllll;
    public CameraAspectMode llIIlIIlll;
    public int llIIlIlIIl;
    public SurfaceHolder.Callback lllIIIlIlI;
    public int lllIlIlIIl;

    public IllIIIllII(Context context) {
        super(context);
        this.llIIlIlIIl = 0;
        this.IlIllIlIIl = 0;
        this.IllIIIllII = 0;
        this.llIIIlllll = 0;
        this.IllIIIIllI = 1;
        this.llIIlIIlll = CameraAspectMode.ASPECT_FIT;
        this.IIlIIIllIl = 1.0f;
        this.IlIllIlllI = -1;
        this.lllIlIlIIl = -1;
        this.IlIlllllII = new Handler();
        this.IllIIlIIII = new GestureDetector(context, new llIIlIlIIl(this));
        this.lIIIIIlIlI = new ScaleGestureDetector(context, new IlIllIlIIl(this));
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
        IlllllIIll.llIIlIlIIl(this.IllIIIIllI, fArr);
        IlllllIIll.llIIlIlIIl(this.IllIIIIllI, fArr2);
        IlllllIIll.llIIlIlIIl(this.IllIIIIllI, fArr3);
        IlllllIIll.llIIlIlIIl(this.IllIIIIllI, fArr4);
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
        if (this.llIIlIIlll == CameraAspectMode.ASPECT_FILL) {
            int i = this.lllIlIlIIl;
            iRound += i;
            iRound3 += i;
            int i2 = this.IlIllIlllI;
            iRound2 += i2;
            iRound4 += i2;
        }
        return new Rect(iRound, iRound2, iRound3, iRound4);
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final void dispose() {
        this.lIlIIIIlIl = null;
        this.lIIIIIllll = null;
        this.lllIIIlIlI = null;
        this.IllIIlIIII = null;
        this.lIIIIIlIlI = null;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public View getView() {
        return this;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public int getVisibleHeight() {
        return this.llIIIlllll;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public int getVisibleWidth() {
        return this.IllIIIllII;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final void installCallback(llIlIIIIIl lliliiiiil) {
        this.lllIIIlIlI = lliliiiiil.IllIIIIllI().llIIlIlIIl();
        getHolder().addCallback(this.lllIIIlIlI);
        getHolder().setType(3);
        if (lliliiiiil instanceof lllllIlIll) {
            this.lIIIIIllll = (lllllIlIll) lliliiiiil;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.lllIlIlIIl = i;
        this.IlIllIlllI = i2;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i4 = this.llIIlIlIIl;
        if (i4 == 0 || (i3 = this.IlIllIlIIl) == 0) {
            setMeasuredDimension(size, size2);
            this.IllIIIllII = size;
            this.llIIIlllll = size2;
            return;
        }
        if (IlllllIIll.llIIlIlIIl(getContext())) {
            i4 = this.IlIllIlIIl;
            i3 = this.llIIlIlIIl;
            Log.d(this, "Activity is in portrait mode, preview size used for layouting is {}x{}", Integer.valueOf(i4), Integer.valueOf(i3));
        }
        if (this.llIIlIIlll != CameraAspectMode.ASPECT_FIT) {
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
            float f = this.IIlIIIllIl;
            setMeasuredDimension((int) (size * f), (int) (size2 * f));
            return;
        }
        Log.d(this, "Measuring size in ASPECT_FIT mode", new Object[0]);
        int i7 = size * i3;
        int i8 = size2 * i4;
        if (i7 > i8) {
            Log.d(this, "width*previewHeight ({}*{}) > height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
            this.IllIIIllII = i8 / i3;
            this.llIIIlllll = size2;
        } else {
            Log.d(this, "width*previewHeight ({}*{}) <= height*previewWidth ({}*{})", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(size2), Integer.valueOf(i4));
            this.llIIIlllll = i7 / i4;
            this.IllIIIllII = size;
        }
        float f2 = this.IllIIIllII;
        float f3 = this.IIlIIIllIl;
        setMeasuredDimension((int) (f2 * f3), (int) (this.llIIIlllll * f3));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.lIlIIIIlIl == null) {
            return false;
        }
        return this.IllIIlIIII.onTouchEvent(motionEvent) || this.lIIIIIlIlI.onTouchEvent(motionEvent);
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final void removeCallback() {
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setAspectMode(CameraAspectMode cameraAspectMode) {
        this.llIIlIIlll = cameraAspectMode;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setCameraViewEventListener(ICameraView.CameraViewEventListener cameraViewEventListener) {
        this.lIlIIIIlIl = cameraViewEventListener;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setDeviceNaturalOrientationLandscape(boolean z) {
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setHostActivityOrientation(int i) {
        this.IllIIIIllI = i;
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public final void setPreviewSize(int i, int i2) {
        this.IlIllIlIIl = i2;
        this.llIIlIlIIl = i;
        this.IlIlllllII.post(new llIIlllIll(this));
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setPreviewZoomScale(float f) {
        this.IIlIIIllIl = f;
        requestLayout();
    }

    @Override // com.microblink.blinkcard.view.surface.ICameraView
    public void setRotation(int i) {
        lllllIlIll lllllilill = this.lIIIIIllll;
        if (lllllilill != null) {
            lllllilill.IlIllIlIIl(i);
        }
    }
}
