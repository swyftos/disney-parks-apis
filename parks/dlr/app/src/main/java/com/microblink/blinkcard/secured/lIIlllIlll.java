package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LayoutAnimationController;
import com.microblink.blinkcard.util.b;
import dg0.t;
import mf0.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class lIIlllIlll extends ViewGroup {
    public final Matrix a;
    public a b;
    public a c;
    public boolean d;
    public int e;
    public int f;

    public lIIlllIlll(Context context, int i, a aVar, boolean z, int i2) {
        super(context);
        this.a = new Matrix();
        a aVar2 = a.ORIENTATION_PORTRAIT;
        this.b = aVar2;
        this.c = aVar2;
        this.d = true;
        this.e = 500;
        this.f = 1;
        setClipChildren(false);
        this.f = i;
        this.c = aVar;
        this.b = b(aVar);
        this.d = z;
        this.e = i2;
        if (isInEditMode()) {
            return;
        }
        setLayerType(2, null);
    }

    public final t a(a aVar, a aVar2) {
        b.a(this, "Creating animation from {} to {}", aVar, aVar2);
        b.a(this, "Width: {},  heigth: {}", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
        a aVar3 = a.ORIENTATION_PORTRAIT;
        if (aVar == aVar3) {
            if (aVar2 == a.ORIENTATION_LANDSCAPE_RIGHT) {
                return new t(0.0f, 90.0f, getWidth(), getHeight(), true);
            }
            if (aVar2 == a.ORIENTATION_LANDSCAPE_LEFT) {
                return new t(0.0f, -90.0f, getWidth(), getHeight(), true);
            }
            if (aVar2 == a.ORIENTATION_PORTRAIT_UPSIDE) {
                return new t(0.0f, 180.0f, getWidth(), getHeight(), false);
            }
            return null;
        }
        a aVar4 = a.ORIENTATION_LANDSCAPE_RIGHT;
        if (aVar == aVar4) {
            if (aVar2 == aVar3) {
                return new t(90.0f, 0.0f, getWidth(), getHeight(), false);
            }
            if (aVar2 == a.ORIENTATION_PORTRAIT_UPSIDE) {
                return new t(90.0f, 180.0f, getWidth(), getHeight(), false);
            }
            if (aVar2 == a.ORIENTATION_LANDSCAPE_LEFT) {
                return new t(90.0f, -90.0f, getWidth(), getHeight(), true);
            }
            return null;
        }
        a aVar5 = a.ORIENTATION_PORTRAIT_UPSIDE;
        if (aVar == aVar5) {
            if (aVar2 == aVar4) {
                return new t(180.0f, 90.0f, getWidth(), getHeight(), true);
            }
            if (aVar2 == a.ORIENTATION_LANDSCAPE_LEFT) {
                return new t(180.0f, 270.0f, getWidth(), getHeight(), true);
            }
            if (aVar2 == aVar3) {
                return new t(180.0f, 0.0f, getWidth(), getHeight(), false);
            }
            return null;
        }
        if (aVar == a.ORIENTATION_LANDSCAPE_LEFT) {
            if (aVar2 == aVar3) {
                return new t(-90.0f, 0.0f, getWidth(), getHeight(), false);
            }
            if (aVar2 == aVar5) {
                return new t(270.0f, 180.0f, getWidth(), getHeight(), false);
            }
            if (aVar2 == aVar4) {
                return new t(-90.0f, 90.0f, getWidth(), getHeight(), true);
            }
        }
        return null;
    }

    public final a b(a aVar) {
        int i;
        int iOrdinal = aVar.ordinal();
        int i2 = this.f;
        if (i2 == 0) {
            i = 3;
        } else if (i2 != 8) {
            i = i2 != 9 ? 0 : 2;
        } else {
            i = 1;
        }
        a aVar2 = a.values()[(iOrdinal + i) % 4];
        b.a(this, "Normalized orientation {} to {}", aVar, aVar2);
        return aVar2;
    }

    public final void c() {
        int width = getWidth();
        int height = getHeight();
        Matrix matrix = new Matrix();
        a aVar = this.b;
        if (aVar == a.ORIENTATION_LANDSCAPE_RIGHT) {
            matrix.preTranslate(width, 0.0f);
            matrix.preRotate(90.0f);
        } else if (aVar == a.ORIENTATION_LANDSCAPE_LEFT) {
            matrix.preTranslate(0.0f, height);
            matrix.preRotate(-90.0f);
        } else if (aVar != a.ORIENTATION_PORTRAIT && aVar == a.ORIENTATION_PORTRAIT_UPSIDE) {
            matrix.preTranslate(width, height);
            matrix.preRotate(180.0f);
        }
        matrix.invert(this.a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float[] fArr = {motionEventObtain.getRawX(), motionEventObtain.getRawY()};
        b.a(this, "Tap coordinate: ({}, {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        b.a(this, "Location on screen: ({}, {})", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        float f = fArr[0] - iArr[0];
        fArr[0] = f;
        fArr[1] = fArr[1] - iArr[1];
        b.a(this, "View-normalized tap coordinate: ({}, {})", Float.valueOf(f), Float.valueOf(fArr[1]));
        this.a.mapPoints(fArr);
        b.a(this, "Mapped tap coordinate: ({} {})", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        motionEventObtain.setLocation(fArr[0], fArr[1]);
        return super.dispatchTouchEvent(motionEventObtain);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        b.a(this, "Rotatable view group ({} childs) layouting to: top: {} bottom: {}, left: {}, right: {} (changed: {}) ", Integer.valueOf(childCount), Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i3), Boolean.valueOf(z));
        int width = getWidth();
        int height = getHeight();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(getChildDrawingOrder(childCount, i5));
            if (this.b.isHorizontal()) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(height, 1073741824), View.MeasureSpec.makeMeasureSpec(width, 1073741824));
                b.g(this, "Horizontal layouting child {} to: top: {} bottom: {}, left: {}, right: {}", Integer.valueOf(i5), 0, Integer.valueOf(width), 0, Integer.valueOf(height));
                childAt.layout(0, 0, height, width);
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
                b.g(this, "Vertical layouting child {} to: top: {} bottom: {}, left: {}, right: {}", Integer.valueOf(i5), 0, Integer.valueOf(height), 0, Integer.valueOf(width));
                childAt.layout(0, 0, width, height);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iResolveSize = View.resolveSize(getSuggestedMinimumWidth(), i);
        int iResolveSize2 = View.resolveSize(getSuggestedMinimumHeight(), i2);
        if (!this.b.isHorizontal()) {
            iResolveSize2 = iResolveSize;
            iResolveSize = iResolveSize2;
        }
        b.a(this, "Measured dimension: {}x{}", Integer.valueOf(iResolveSize2), Integer.valueOf(iResolveSize));
        setMeasuredDimension(iResolveSize2, iResolveSize);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b.a(this, "[RotatableViewGroup] size changed from {}x{} to {}x{}", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2));
        if (i == i3 && i2 == i4) {
            return;
        }
        t tVarA = a(a.ORIENTATION_PORTRAIT, this.b);
        if (tVarA != null) {
            tVarA.setFillEnabled(true);
            tVarA.setDuration(0L);
            tVarA.setFillAfter(true);
            tVarA.setFillBefore(true);
            setLayoutAnimation(new LayoutAnimationController(tVarA));
            startLayoutAnimation();
        }
        c();
    }

    public void setAnimateRotation(boolean z) {
        this.d = z;
    }

    public void setAnimationDuration(int i) {
        this.e = i;
    }

    public void setHostActivityOrientation(int i) {
        this.f = i;
        setOrientation(this.c);
    }

    public void setInitialOrientation(a aVar) {
        this.c = aVar;
        this.b = b(aVar);
    }

    public void setOrientation(a aVar) {
        invalidate();
        this.c = aVar;
        a aVarB = b(aVar);
        t tVarA = a(this.b, aVarB);
        if (tVarA != null) {
            tVarA.setFillAfter(true);
            if (this.d) {
                tVarA.setDuration(this.e);
            } else {
                tVarA.setDuration(0L);
            }
            setLayoutAnimation(new LayoutAnimationController(tVarA));
            startLayoutAnimation();
        } else {
            requestLayout();
        }
        this.b = aVarB;
        c();
        b.a(this, "Set orientation: " + this.b, new Object[0]);
    }
}
