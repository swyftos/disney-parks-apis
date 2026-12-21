package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LayoutAnimationController;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIlllIlll extends ViewGroup {
    public Orientation IlIllIlIIl;
    public int IllIIIIllI;
    public Orientation IllIIIllII;
    public int lIlIIIIlIl;
    public boolean llIIIlllll;
    public final Matrix llIIlIlIIl;

    public lIIlllIlll(Context context, int i, Orientation orientation, boolean z, int i2) {
        super(context);
        this.llIIlIlIIl = new Matrix();
        Orientation orientation2 = Orientation.ORIENTATION_PORTRAIT;
        this.IlIllIlIIl = orientation2;
        this.IllIIIllII = orientation2;
        this.llIIIlllll = true;
        this.IllIIIIllI = 500;
        this.lIlIIIIlIl = 1;
        setClipChildren(false);
        this.lIlIIIIlIl = i;
        this.IllIIIllII = orientation;
        this.IlIllIlIIl = llIIlIlIIl(orientation);
        this.llIIIlllll = z;
        this.IllIIIIllI = i2;
        if (isInEditMode()) {
            return;
        }
        setLayerType(2, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float[] fArr = {motionEventObtain.getRawX(), motionEventObtain.getRawY()};
        Log.d(this, "Tap coordinate: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        Log.d(this, "Location on screen: ({}, {})", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        float f = fArr[0] - iArr[0];
        fArr[0] = f;
        fArr[1] = fArr[1] - iArr[1];
        Log.d(this, "View-normalized tap coordinate: ({}, {})", Float.valueOf(f), Float.valueOf(fArr[1]));
        this.llIIlIlIIl.mapPoints(fArr);
        Log.d(this, "Mapped tap coordinate: ({} {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        motionEventObtain.setLocation(fArr[0], fArr[1]);
        return super.dispatchTouchEvent(motionEventObtain);
    }

    public final Orientation llIIlIlIIl(Orientation orientation) {
        int i;
        int iOrdinal = orientation.ordinal();
        int i2 = this.lIlIIIIlIl;
        if (i2 == 0) {
            i = 3;
        } else if (i2 != 8) {
            i = i2 != 9 ? 0 : 2;
        } else {
            i = 1;
        }
        Orientation orientation2 = Orientation.values()[(iOrdinal + i) % 4];
        Log.d(this, "Normalized orientation {} to {}", orientation, orientation2);
        return orientation2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        Log.d(this, "Rotatable view group ({} childs) layouting to: top: {} bottom: {}, left: {}, right: {} (changed: {}) ", Integer.valueOf(childCount), Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i3), Boolean.valueOf(z));
        int width = getWidth();
        int height = getHeight();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(getChildDrawingOrder(childCount, i5));
            if (this.IlIllIlIIl.isHorizontal()) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(height, 1073741824), View.MeasureSpec.makeMeasureSpec(width, 1073741824));
                Log.i(this, "Horizontal layouting child {} to: top: {} bottom: {}, left: {}, right: {}", Integer.valueOf(i5), 0, Integer.valueOf(width), 0, Integer.valueOf(height));
                childAt.layout(0, 0, height, width);
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
                Log.i(this, "Vertical layouting child {} to: top: {} bottom: {}, left: {}, right: {}", Integer.valueOf(i5), 0, Integer.valueOf(height), 0, Integer.valueOf(width));
                childAt.layout(0, 0, width, height);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iResolveSize = View.resolveSize(getSuggestedMinimumWidth(), i);
        int iResolveSize2 = View.resolveSize(getSuggestedMinimumHeight(), i2);
        if (!this.IlIllIlIIl.isHorizontal()) {
            iResolveSize2 = iResolveSize;
            iResolveSize = iResolveSize2;
        }
        Log.d(this, "Measured dimension: {}x{}", Integer.valueOf(iResolveSize2), Integer.valueOf(iResolveSize));
        setMeasuredDimension(iResolveSize2, iResolveSize);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Log.d(this, "[RotatableViewGroup] size changed from {}x{} to {}x{}", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2));
        if (i == i3 && i2 == i4) {
            return;
        }
        IIIlllIIII iIIlllIIIILlIIlIlIIl = llIIlIlIIl(Orientation.ORIENTATION_PORTRAIT, this.IlIllIlIIl);
        if (iIIlllIIIILlIIlIlIIl != null) {
            iIIlllIIIILlIIlIlIIl.setFillEnabled(true);
            iIIlllIIIILlIIlIlIIl.setDuration(0L);
            iIIlllIIIILlIIlIlIIl.setFillAfter(true);
            iIIlllIIIILlIIlIlIIl.setFillBefore(true);
            setLayoutAnimation(new LayoutAnimationController(iIIlllIIIILlIIlIlIIl));
            startLayoutAnimation();
        }
        llIIlIlIIl();
    }

    public void setAnimateRotation(boolean z) {
        this.llIIIlllll = z;
    }

    public void setAnimationDuration(int i) {
        this.IllIIIIllI = i;
    }

    public void setHostActivityOrientation(int i) {
        this.lIlIIIIlIl = i;
        setOrientation(this.IllIIIllII);
    }

    public void setInitialOrientation(Orientation orientation) {
        this.IllIIIllII = orientation;
        this.IlIllIlIIl = llIIlIlIIl(orientation);
    }

    public void setOrientation(Orientation orientation) {
        invalidate();
        this.IllIIIllII = orientation;
        Orientation orientationLlIIlIlIIl = llIIlIlIIl(orientation);
        IIIlllIIII iIIlllIIIILlIIlIlIIl = llIIlIlIIl(this.IlIllIlIIl, orientationLlIIlIlIIl);
        if (iIIlllIIIILlIIlIlIIl != null) {
            iIIlllIIIILlIIlIlIIl.setFillAfter(true);
            if (this.llIIIlllll) {
                iIIlllIIIILlIIlIlIIl.setDuration(this.IllIIIIllI);
            } else {
                iIIlllIIIILlIIlIlIIl.setDuration(0L);
            }
            setLayoutAnimation(new LayoutAnimationController(iIIlllIIIILlIIlIlIIl));
            startLayoutAnimation();
        } else {
            requestLayout();
        }
        this.IlIllIlIIl = orientationLlIIlIlIIl;
        llIIlIlIIl();
        Log.d(this, "Set orientation: " + this.IlIllIlIIl, new Object[0]);
    }

    public final IIIlllIIII llIIlIlIIl(Orientation orientation, Orientation orientation2) {
        Log.d(this, "Creating animation from {} to {}", orientation, orientation2);
        Log.d(this, "Width: {},  heigth: {}", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
        Orientation orientation3 = Orientation.ORIENTATION_PORTRAIT;
        if (orientation == orientation3) {
            if (orientation2 == Orientation.ORIENTATION_LANDSCAPE_RIGHT) {
                return new IIIlllIIII(0.0f, 90.0f, getWidth(), getHeight(), true);
            }
            if (orientation2 == Orientation.ORIENTATION_LANDSCAPE_LEFT) {
                return new IIIlllIIII(0.0f, -90.0f, getWidth(), getHeight(), true);
            }
            if (orientation2 == Orientation.ORIENTATION_PORTRAIT_UPSIDE) {
                return new IIIlllIIII(0.0f, 180.0f, getWidth(), getHeight(), false);
            }
            return null;
        }
        Orientation orientation4 = Orientation.ORIENTATION_LANDSCAPE_RIGHT;
        if (orientation == orientation4) {
            if (orientation2 == orientation3) {
                return new IIIlllIIII(90.0f, 0.0f, getWidth(), getHeight(), false);
            }
            if (orientation2 == Orientation.ORIENTATION_PORTRAIT_UPSIDE) {
                return new IIIlllIIII(90.0f, 180.0f, getWidth(), getHeight(), false);
            }
            if (orientation2 == Orientation.ORIENTATION_LANDSCAPE_LEFT) {
                return new IIIlllIIII(90.0f, -90.0f, getWidth(), getHeight(), true);
            }
            return null;
        }
        Orientation orientation5 = Orientation.ORIENTATION_PORTRAIT_UPSIDE;
        if (orientation == orientation5) {
            if (orientation2 == orientation4) {
                return new IIIlllIIII(180.0f, 90.0f, getWidth(), getHeight(), true);
            }
            if (orientation2 == Orientation.ORIENTATION_LANDSCAPE_LEFT) {
                return new IIIlllIIII(180.0f, 270.0f, getWidth(), getHeight(), true);
            }
            if (orientation2 == orientation3) {
                return new IIIlllIIII(180.0f, 0.0f, getWidth(), getHeight(), false);
            }
            return null;
        }
        if (orientation == Orientation.ORIENTATION_LANDSCAPE_LEFT) {
            if (orientation2 == orientation3) {
                return new IIIlllIIII(-90.0f, 0.0f, getWidth(), getHeight(), false);
            }
            if (orientation2 == orientation5) {
                return new IIIlllIIII(270.0f, 180.0f, getWidth(), getHeight(), false);
            }
            if (orientation2 == orientation4) {
                return new IIIlllIIII(-90.0f, 90.0f, getWidth(), getHeight(), true);
            }
        }
        return null;
    }

    public final void llIIlIlIIl() {
        int width = getWidth();
        int height = getHeight();
        Matrix matrix = new Matrix();
        Orientation orientation = this.IlIllIlIIl;
        if (orientation == Orientation.ORIENTATION_LANDSCAPE_RIGHT) {
            matrix.preTranslate(width, 0.0f);
            matrix.preRotate(90.0f);
        } else if (orientation == Orientation.ORIENTATION_LANDSCAPE_LEFT) {
            matrix.preTranslate(0.0f, height);
            matrix.preRotate(-90.0f);
        } else if (orientation != Orientation.ORIENTATION_PORTRAIT && orientation == Orientation.ORIENTATION_PORTRAIT_UPSIDE) {
            matrix.preTranslate(width, height);
            matrix.preRotate(180.0f);
        }
        matrix.invert(this.llIIlIlIIl);
    }
}
