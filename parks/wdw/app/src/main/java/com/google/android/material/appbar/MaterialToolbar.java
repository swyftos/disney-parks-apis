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
import gb0.i;
import gb0.j;
import qa0.l;

/* JADX INFO: loaded from: classes30.dex */
public class MaterialToolbar extends Toolbar {
    private static final int p0 = l.Widget_MaterialComponents_Toolbar;
    private static final ImageView.ScaleType[] q0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private Integer W;
    private boolean h0;
    private boolean m0;
    private ImageView.ScaleType n0;
    private Boolean o0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.toolbarStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Pair<Integer, Integer> S(TextView textView, TextView textView2) {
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
    private void T(Context context) {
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
    private void U(View view, Pair<Integer, Integer> pair) {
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

    private void V() {
        if (this.h0 || this.m0) {
            TextView textViewG = m.g(this);
            TextView textViewE = m.e(this);
            if (textViewG == null && textViewE == null) {
                return;
            }
            Pair<Integer, Integer> pairS = S(textViewG, textViewE);
            if (this.h0 && textViewG != null) {
                U(textViewG, pairS);
            }
            if (!this.m0 || textViewE == null) {
                return;
            }
            U(textViewE, pairS);
        }
    }

    private Drawable W(Drawable drawable) {
        if (drawable == null || this.W == null) {
            return drawable;
        }
        Drawable drawableR = n4.a.r(drawable.mutate());
        drawableR.setTint(this.W.intValue());
        return drawableR;
    }

    private void X() {
        ImageView imageViewC = m.c(this);
        if (imageViewC != null) {
            Boolean bool = this.o0;
            if (bool != null) {
                imageViewC.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.n0;
            if (scaleType != null) {
                imageViewC.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.n0;
    }

    public Integer getNavigationIconTint() {
        return this.W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.e(this);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        V();
        X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f) {
        super/*android.view.View*/.setElevation(f);
        j.d(this, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.o0;
        if (bool == null || bool.booleanValue() != z) {
            this.o0 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.n0 != scaleType) {
            this.n0 = scaleType;
            requestLayout();
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(W(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.W = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSubtitleCentered(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitleCentered(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        int i2 = p0;
        super(ib0.a.d(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, qa0.m.MaterialToolbar, i, i2, new int[0]);
        if (typedArrayI.hasValue(qa0.m.MaterialToolbar_navigationIconTint)) {
            setNavigationIconTint(typedArrayI.getColor(qa0.m.MaterialToolbar_navigationIconTint, -1));
        }
        this.h0 = typedArrayI.getBoolean(qa0.m.MaterialToolbar_titleCentered, false);
        this.m0 = typedArrayI.getBoolean(qa0.m.MaterialToolbar_subtitleCentered, false);
        int i3 = typedArrayI.getInt(qa0.m.MaterialToolbar_logoScaleType, -1);
        if (i3 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = q0;
            if (i3 < scaleTypeArr.length) {
                this.n0 = scaleTypeArr[i3];
            }
        }
        if (typedArrayI.hasValue(qa0.m.MaterialToolbar_logoAdjustViewBounds)) {
            this.o0 = Boolean.valueOf(typedArrayI.getBoolean(qa0.m.MaterialToolbar_logoAdjustViewBounds, false));
        }
        typedArrayI.recycle();
        T(context2);
    }
}
