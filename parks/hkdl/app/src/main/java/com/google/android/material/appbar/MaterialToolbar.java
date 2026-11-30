package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.m;
import pa0.i;
import pa0.j;
import z90.l;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class MaterialToolbar extends Toolbar {
    private static final int f = l.K;
    private static final ImageView.ScaleType[] g = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private Integer a;
    private boolean b;
    private boolean c;
    private ImageView.ScaleType d;
    private Boolean e;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.S);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Pair<Integer, Integer> a(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : com.google.android.material.drawable.a.f(background);
        if (colorStateListValueOf != null) {
            i iVar = new i();
            iVar.i0(colorStateListValueOf);
            iVar.W(context);
            iVar.h0(getElevation());
            setBackground(iVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i += iMax;
            i2 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i, view.getTop(), i2, view.getBottom());
    }

    private void d() {
        if (this.b || this.c) {
            TextView textViewG = m.g(this);
            TextView textViewE = m.e(this);
            if (textViewG == null && textViewE == null) {
                return;
            }
            Pair<Integer, Integer> pairA = a(textViewG, textViewE);
            if (this.b && textViewG != null) {
                c(textViewG, pairA);
            }
            if (!this.c || textViewE == null) {
                return;
            }
            c(textViewE, pairA);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable == null || this.a == null) {
            return drawable;
        }
        Drawable drawableR = j4.a.r(drawable.mutate());
        drawableR.setTint(this.a.intValue());
        return drawableR;
    }

    private void f() {
        ImageView imageViewC = m.c(this);
        if (imageViewC != null) {
            Boolean bool = this.e;
            if (bool != null) {
                imageViewC.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.d;
            if (scaleType != null) {
                imageViewC.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.d;
    }

    public Integer getNavigationIconTint() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.e(this);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d();
        f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f2) {
        super/*android.view.View*/.setElevation(f2);
        j.d(this, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.d != scaleType) {
            this.d = scaleType;
            requestLayout();
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(e(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.a = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSubtitleCentered(boolean z) {
        if (this.c != z) {
            this.c = z;
            requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitleCentered(boolean z) {
        if (this.b != z) {
            this.b = z;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        int i2 = f;
        super(ra0.a.d(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, z90.m.H5, i, i2, new int[0]);
        if (typedArrayI.hasValue(z90.m.K5)) {
            setNavigationIconTint(typedArrayI.getColor(z90.m.K5, -1));
        }
        this.b = typedArrayI.getBoolean(z90.m.M5, false);
        this.c = typedArrayI.getBoolean(z90.m.L5, false);
        int i3 = typedArrayI.getInt(z90.m.J5, -1);
        if (i3 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = g;
            if (i3 < scaleTypeArr.length) {
                this.d = scaleTypeArr[i3];
            }
        }
        if (typedArrayI.hasValue(z90.m.I5)) {
            this.e = Boolean.valueOf(typedArrayI.getBoolean(z90.m.I5, false));
        }
        typedArrayI.recycle();
        b(context2);
    }
}
