package com.microblink.blinkcard.secured;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.view.View;
import com.microblink.blinkcard.geometry.Quadrilateral;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.OnSizeChangedListener;
import com.microblink.blinkcard.view.recognition.DetectionStatus;
import com.microblink.blinkcard.view.viewfinder.quadview.QuadViewAnimationListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIlIIllIII extends View implements ValueAnimator.AnimatorUpdateListener {
    public int IIlIIIllIl;
    public final lIIllllllI IlIIlIIIII;
    public int IlIIlllIIl;
    public double IlIllIlIIl;
    public Quadrilateral IlIllIlllI;
    public lIllIlIlII IlIlllllII;
    public int IllIIIIllI;
    public int IllIIIllII;
    public int IllIIlIIII;
    public boolean lIIIIIlIlI;
    public long lIIIIIllll;
    public int lIlIIIIlIl;
    public OnSizeChangedListener lIllIIlIIl;
    public boolean lIlllIlIlI;
    public int llIIIlllll;
    public ValueAnimator llIIlIIIll;
    public int llIIlIIlll;
    public double llIIlIlIIl;
    public boolean llIllIIlll;
    public Quadrilateral lllIIIlIlI;
    public QuadViewAnimationListener lllIIlIIlI;
    public int lllIlIlIIl;
    public final Handler lllllIlIll;

    public IIlIIllIII(Context context, lIllIlIlII lillililii, double d, double d2, int i) {
        super(context);
        this.llIIlIlIIl = 0.11d;
        this.IlIllIlIIl = 0.11d;
        this.IllIIIllII = -1;
        this.llIIIlllll = -1;
        this.IllIIIIllI = -1;
        this.lIlIIIIlIl = -1;
        this.llIIlIIlll = -1;
        this.IIlIIIllIl = -1;
        this.lIIIIIllll = 500L;
        this.lllIIIlIlI = new Quadrilateral();
        this.IlIllIlllI = new Quadrilateral();
        this.IlIlllllII = null;
        this.llIIlIIIll = null;
        this.IlIIlllIIl = 1;
        this.llIllIIlll = false;
        this.lllllIlIll = new Handler();
        this.lIlllIlIlI = true;
        this.IlIIlIIIII = new lIIllllllI(this);
        llIIlIlIIl(lillililii, d, d2, i);
    }

    public lIllIlIlII getQuadDrawer() {
        return this.IlIlllllII;
    }

    public final void llIIlIlIIl(lIllIlIlII lillililii, double d, double d2, int i) {
        this.IlIlllllII = lillililii;
        this.IlIllIlIIl = d2;
        this.llIIlIlIIl = d;
        this.lllIlIlIIl = getResources().getColor(R.color.mb_default_frame);
        this.IllIIlIIII = getResources().getColor(R.color.mb_recognized_frame);
        setBackgroundColor(0);
        this.IlIIlllIIl = i;
        if (isInEditMode()) {
            return;
        }
        setLayerType(2, lillililii.llIIlIlIIl());
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.lllIIIlIlI = (Quadrilateral) valueAnimator.getAnimatedValue();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.IIlIIIllIl <= 0;
        if (this.IllIIIllII == -1) {
            this.IllIIIllII = getWidth();
        }
        if (this.llIIIlllll == -1) {
            this.llIIIlllll = getHeight();
        }
        int i = this.IllIIIllII;
        int i2 = (int) ((1.0d - this.llIIlIlIIl) * ((double) i));
        int i3 = this.llIIIlllll;
        int i4 = (i3 - ((int) ((1.0d - this.IlIllIlIIl) * ((double) i3)))) / 2;
        this.IllIIIIllI = i4;
        int i5 = (i - i2) / 2;
        this.lIlIIIIlIl = i5;
        int i6 = i - i5;
        this.llIIlIIlll = i6;
        int i7 = i3 - i4;
        this.IIlIIIllIl = i7;
        int i8 = this.IlIIlllIIl;
        if (i8 == 8 || i8 == 9) {
            this.IllIIIIllI = i7;
            this.IIlIIIllIl = i4;
            this.lIlIIIIlIl = i6;
            this.llIIlIIlll = i5;
        }
        if (z) {
            this.lllIIIlIlI.setMargins(this.IllIIIIllI, this.IIlIIIllIl, this.lIlIIIIlIl, this.llIIlIIlll, i8);
            this.lllIIIlIlI.setColor(this.lllIlIlIIl);
            this.lllIIIlIlI.setIsDefaultQuad(true);
            if (this.llIllIIlll) {
                this.lllIIIlIlI.mirror(this.IllIIIllII, this.llIIIlllll, this.IlIIlllIIl);
            }
            this.IlIllIlllI.setMargins(this.IllIIIIllI, this.IIlIIIllIl, this.lIlIIIIlIl, this.llIIlIIlll, this.IlIIlllIIl);
            this.IlIllIlllI.setColor(this.lllIlIlIIl);
            this.IlIllIlllI.setIsDefaultQuad(true);
            if (this.llIllIIlll) {
                this.IlIllIlllI.mirror(this.IllIIIllII, this.llIIIlllll, this.IlIIlllIIl);
            }
        } else if (this.lllIIIlIlI.isDefaultQuad() && !this.lllIIIlIlI.matchesMargins(this.IllIIIIllI, this.IIlIIIllIl, this.lIlIIIIlIl, this.llIIlIIlll, this.IlIIlllIIl)) {
            this.lllIIIlIlI.setMargins(this.IllIIIIllI, this.IIlIIIllIl, this.lIlIIIIlIl, this.llIIlIIlll, this.IlIIlllIIl);
            this.lllIIIlIlI.setColor(this.lllIlIlIIl);
            this.lllIIIlIlI.setIsDefaultQuad(true);
            if (this.llIllIIlll) {
                this.lllIIIlIlI.mirror(this.IllIIIllII, this.llIIIlllll, this.IlIIlllIIl);
            }
            this.IlIllIlllI.setMargins(this.IllIIIIllI, this.IIlIIIllIl, this.lIlIIIIlIl, this.llIIlIIlll, this.IlIIlllIIl);
            this.IlIllIlllI.setColor(this.lllIlIlIIl);
            this.IlIllIlllI.setIsDefaultQuad(true);
            if (this.llIllIIlll) {
                this.IlIllIlllI.mirror(this.IllIIIllII, this.llIIIlllll, this.IlIIlllIIl);
            }
        }
        this.IlIlllllII.llIIlIlIIl(this.lllIIIlIlI, canvas);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.IllIIIllII = getWidth();
        this.llIIIlllll = getHeight();
        Log.d(this, "QuadView layouting to size: {}x{}", Integer.valueOf(this.IllIIIllII), Integer.valueOf(this.llIIIlllll));
        OnSizeChangedListener onSizeChangedListener = this.lIllIIlIIl;
        if (onSizeChangedListener != null) {
            onSizeChangedListener.onSizeChanged(this.IllIIIllII, this.llIIIlllll);
        }
    }

    public void setAnimationDuration(long j) {
        this.lIIIIIllll = j;
    }

    public void setAnimationListener(QuadViewAnimationListener quadViewAnimationListener) {
        this.lllIIlIIlI = quadViewAnimationListener;
    }

    public void setDefaultQuadColor(int i) {
        this.lllIlIlIIl = i;
    }

    public void setDetectedQuadColor(int i) {
        this.IllIIlIIII = i;
    }

    public void setHostActivityOrientation(int i) {
        int i2 = this.IlIIlllIIl;
        boolean z = true;
        if (((i2 != 1 && i2 != 9) || (i != 0 && i != 8)) && ((i2 != 0 && i2 != 8) || (i != 1 && i != 9))) {
            z = false;
        }
        this.IlIIlllIIl = i;
        if (z) {
            double d = this.IlIllIlIIl;
            this.IlIllIlIIl = this.llIIlIlIIl;
            this.llIIlIlIIl = d;
        }
    }

    public void setMirrored(boolean z) {
        this.llIllIIlll = z;
    }

    public void setMovable(boolean z) {
        this.lIlllIlIlI = z;
    }

    public void setOnSizeChangedListener(OnSizeChangedListener onSizeChangedListener) {
        this.lIllIIlIIl = onSizeChangedListener;
    }

    public final boolean llIIlIlIIl() {
        ValueAnimator valueAnimator = this.llIIlIIIll;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    public final void llIIlIlIIl(DetectionStatus detectionStatus) {
        if (detectionStatus != DetectionStatus.SUCCESS && (detectionStatus == DetectionStatus.FAILED || !this.lIIIIIlIlI)) {
            this.IlIllIlllI.setColor(this.lllIlIlIIl);
        } else {
            this.IlIllIlllI.setColor(this.IllIIlIIII);
        }
        if (this.IllIIIIllI != this.IIlIIIllIl) {
            this.lllllIlIll.post(new IlIlIlIIIl(this));
        }
    }

    public final void llIIlIlIIl(double d, double d2) {
        this.llIIlIlIIl = d;
        this.IlIllIlIIl = d2;
        if (this.IllIIIIllI != this.IIlIIIllIl) {
            int i = this.IllIIIllII;
            int i2 = this.llIIIlllll;
            int i3 = (i2 - ((int) ((1.0d - d2) * ((double) i2)))) / 2;
            this.IllIIIIllI = i3;
            int i4 = (i - ((int) ((1.0d - d) * ((double) i)))) / 2;
            this.lIlIIIIlIl = i4;
            int i5 = i - i4;
            this.llIIlIIlll = i5;
            int i6 = i2 - i3;
            this.IIlIIIllIl = i6;
            int i7 = this.IlIIlllIIl;
            if (i7 == 8 || i7 == 9) {
                this.IllIIIIllI = i6;
                this.IIlIIIllIl = i3;
                this.lIlIIIIlIl = i5;
                this.llIIlIIlll = i4;
            }
            this.IlIllIlllI.setMargins(this.IllIIIIllI, this.IIlIIIllIl, this.lIlIIIIlIl, this.llIIlIIlll, i7);
            this.IlIllIlllI.setIsDefaultQuad(true);
            if (this.llIllIIlll) {
                this.IlIllIlllI.mirror(this.IllIIIllII, this.llIIIlllll, this.IlIIlllIIl);
            }
            this.lllIIIlIlI.setIsDefaultQuad(false);
            this.lllllIlIll.post(new IlIlIlIIIl(this));
        }
    }
}
