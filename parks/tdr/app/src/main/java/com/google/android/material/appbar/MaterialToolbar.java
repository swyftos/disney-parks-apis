package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.n;
import n0.Q;
import p043p5.g;
import p043p5.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class MaterialToolbar extends Toolbar {
    private static final int v0 = R$style.Widget_MaterialComponents_Toolbar;
    private static final ImageView.ScaleType[] w0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private Integer q0;
    private boolean r0;
    private boolean s0;
    private ImageView.ScaleType t0;
    private Boolean u0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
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
        if (background == null || (background instanceof ColorDrawable)) {
            g gVar = new g();
            gVar.Z(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            gVar.O(context);
            gVar.Y(Q.t(this));
            Q.o0(this, gVar);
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
        if (this.r0 || this.s0) {
            TextView textViewE = n.e(this);
            TextView textViewC = n.c(this);
            if (textViewE == null && textViewC == null) {
                return;
            }
            Pair<Integer, Integer> pairS = S(textViewE, textViewC);
            if (this.r0 && textViewE != null) {
                U(textViewE, pairS);
            }
            if (!this.s0 || textViewC == null) {
                return;
            }
            U(textViewC, pairS);
        }
    }

    private Drawable W(Drawable drawable) {
        if (drawable == null || this.q0 == null) {
            return drawable;
        }
        Drawable drawableL = d0.a.l(drawable.mutate());
        d0.a.h(drawableL, this.q0.intValue());
        return drawableL;
    }

    private void X() {
        ImageView imageViewB = n.b(this);
        if (imageViewB != null) {
            Boolean bool = this.u0;
            if (bool != null) {
                imageViewB.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.t0;
            if (scaleType != null) {
                imageViewB.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.t0;
    }

    public Integer getNavigationIconTint() {
        return this.q0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        V();
        X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f) {
        super/*android.view.View*/.setElevation(f);
        h.d(this, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.u0;
        if (bool == null || bool.booleanValue() != z) {
            this.u0 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.t0 != scaleType) {
            this.t0 = scaleType;
            requestLayout();
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(W(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.q0 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSubtitleCentered(boolean z) {
        if (this.s0 != z) {
            this.s0 = z;
            requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitleCentered(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        int i2 = v0;
        super(p049r5.a.c(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.MaterialToolbar, i, i2, new int[0]);
        if (typedArrayH.hasValue(R$styleable.MaterialToolbar_navigationIconTint)) {
            setNavigationIconTint(typedArrayH.getColor(R$styleable.MaterialToolbar_navigationIconTint, -1));
        }
        this.r0 = typedArrayH.getBoolean(R$styleable.MaterialToolbar_titleCentered, false);
        this.s0 = typedArrayH.getBoolean(R$styleable.MaterialToolbar_subtitleCentered, false);
        int i3 = typedArrayH.getInt(R$styleable.MaterialToolbar_logoScaleType, -1);
        if (i3 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = w0;
            if (i3 < scaleTypeArr.length) {
                this.t0 = scaleTypeArr[i3];
            }
        }
        if (typedArrayH.hasValue(R$styleable.MaterialToolbar_logoAdjustViewBounds)) {
            this.u0 = Boolean.valueOf(typedArrayH.getBoolean(R$styleable.MaterialToolbar_logoAdjustViewBounds, false));
        }
        typedArrayH.recycle();
        T(context2);
    }
}
