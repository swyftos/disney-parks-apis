package com.microblink.blinkcard.view.viewfinder.points;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import com.microblink.blinkcard.geometry.Point;
import com.microblink.blinkcard.geometry.PointSet;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.secured.IllIlllIll;
import com.microblink.blinkcard.util.Log;
import java.util.List;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class PointSetView extends View implements IDisplayablePointsView, ValueAnimator.AnimatorUpdateListener {
    private final Handler IIlIIIllIl;
    private int IlIllIlIIl;
    private IllIlllIll IlIllIlllI;
    private PointSet IllIIIIllI;
    private int IllIIIllII;
    private final int lIIIIIllll;
    private PointSet lIlIIIIlIl;
    private final int llIIIlllll;
    private ValueAnimator llIIlIIlll;
    private final Paint llIIlIlIIl;
    private final int lllIIIlIlI;
    private int lllIlIlIIl;

    public PointSetView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        super(context, attributeSet);
        this.IlIllIlIIl = -1;
        this.IllIIIllII = -1;
        this.llIIIlllll = 15;
        this.IllIIIIllI = null;
        this.lIlIIIIlIl = null;
        this.llIIlIIlll = null;
        this.IIlIIIllIl = new Handler();
        this.lIIIIIllll = -1;
        this.lllIIIlIlI = -1;
        this.lllIlIlIIl = 1;
        setBackgroundColor(0);
        this.lllIlIlIIl = i;
        Paint paint = new Paint(1);
        this.llIIlIlIIl = paint;
        paint.setStrokeWidth((context.getResources().getDisplayMetrics().densityDpi + 49) / 50);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.lIIIIIllll = i3;
        this.llIIIlllll = i2;
        this.lllIIIlIlI = 16777215 & i3;
        this.IlIllIlllI = new IllIlllIll(0, i3);
        setLayerType(1, null);
    }

    @Override // com.microblink.blinkcard.view.viewfinder.points.IDisplayablePointsView
    public void addDisplayablePointsDetection(DisplayablePointsDetection displayablePointsDetection) {
        setDisplayablePointsDetection(displayablePointsDetection);
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public void clearDisplayedContent() {
        addDisplayablePointsDetection(null);
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public View getView() {
        return this;
    }

    public boolean isAnimationInProgress() {
        ValueAnimator valueAnimator = this.llIIlIIlll;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.IlIllIlllI = (IllIlllIll) valueAnimator.getAnimatedValue();
        invalidate();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        if (this.IlIllIlIIl == -1) {
            this.IlIllIlIIl = getWidth();
        }
        if (this.IllIIIllII == -1) {
            this.IllIIIllII = getHeight();
        }
        PointSet pointSet = this.IllIIIIllI;
        PointSet pointSet2 = this.lIlIIIIlIl;
        if (pointSet != null) {
            this.llIIlIlIIl.setColor(this.IlIllIlllI.llIIlIlIIl);
            pointSet.draw(canvas, this.llIIlIlIIl, this.llIIIlllll);
        }
        if (pointSet2 != null) {
            this.llIIlIlIIl.setColor(this.IlIllIlllI.IlIllIlIIl);
            pointSet2.draw(canvas, this.llIIlIlIIl, this.llIIIlllll);
        }
    }

    @Override // android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.IlIllIlIIl = getWidth();
        this.IllIIIllII = getHeight();
        Log.v(this, "PointSetView layouting to size: {}x{}", Integer.valueOf(this.IlIllIlIIl), Integer.valueOf(this.IllIIIllII));
    }

    @Override // com.microblink.blinkcard.view.viewfinder.points.IDisplayablePointsView
    public void setDisplayablePointsDetection(DisplayablePointsDetection displayablePointsDetection) {
        this.lIlIIIIlIl = this.IllIIIIllI;
        if (displayablePointsDetection != null) {
            List<Point> points = displayablePointsDetection.getTransformedPointSet().getPoints();
            for (Point point : points) {
                int i = this.lllIlIlIIl;
                if (i == 8 || i == 9) {
                    point.mirrorXYInPlace(1.0f, 1.0f);
                }
                float x = point.getX();
                float y = point.getY();
                int i2 = this.lllIlIlIIl;
                if (i2 == 1 || i2 == 9) {
                    point.setX((1.0f - y) * this.IlIllIlIIl);
                    point.setY(x * this.IllIIIllII);
                } else {
                    point.setX(x * this.IlIllIlIIl);
                    point.setY(y * this.IllIIIllII);
                }
            }
            this.IllIIIIllI = new PointSet(points);
        } else {
            this.IllIIIIllI = null;
        }
        this.IIlIIIllIl.post(new llIIlIlIIl(this));
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public void setHostActivityOrientation(int i) {
        this.lllIlIlIIl = i;
    }

    public PointSetView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 15, context.getResources().getColor(R.color.mb_recognized_frame));
    }
}
