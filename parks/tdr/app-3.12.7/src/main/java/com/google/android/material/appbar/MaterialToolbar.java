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
import p159m0.Q;
import p189o5.g;
import p189o5.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final int f30493v0 = R$style.Widget_MaterialComponents_Toolbar;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final ImageView.ScaleType[] f30494w0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Integer f30495q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f30496r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f30497s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private ImageView.ScaleType f30498t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Boolean f30499u0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }

    private Pair<Integer, Integer> S(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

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

    private void U(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    private void V() {
        if (this.f30496r0 || this.f30497s0) {
            TextView textViewE = n.e(this);
            TextView textViewC = n.c(this);
            if (textViewE == null && textViewC == null) {
                return;
            }
            Pair<Integer, Integer> pairS = S(textViewE, textViewC);
            if (this.f30496r0 && textViewE != null) {
                U(textViewE, pairS);
            }
            if (!this.f30497s0 || textViewC == null) {
                return;
            }
            U(textViewC, pairS);
        }
    }

    private Drawable W(Drawable drawable) {
        if (drawable == null || this.f30495q0 == null) {
            return drawable;
        }
        Drawable drawableL = p028c0.a.l(drawable.mutate());
        p028c0.a.h(drawableL, this.f30495q0.intValue());
        return drawableL;
    }

    private void X() {
        ImageView imageViewB = n.b(this);
        if (imageViewB != null) {
            Boolean bool = this.f30499u0;
            if (bool != null) {
                imageViewB.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f30498t0;
            if (scaleType != null) {
                imageViewB.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f30498t0;
    }

    public Integer getNavigationIconTint() {
        return this.f30495q0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        V();
        X();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f30499u0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f30499u0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f30498t0 != scaleType) {
            this.f30498t0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(W(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f30495q0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f30497s0 != z10) {
            this.f30497s0 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f30496r0 != z10) {
            this.f30496r0 = z10;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f30493v0;
        super(p215q5.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.MaterialToolbar, i10, i11, new int[0]);
        if (typedArrayH.hasValue(R$styleable.MaterialToolbar_navigationIconTint)) {
            setNavigationIconTint(typedArrayH.getColor(R$styleable.MaterialToolbar_navigationIconTint, -1));
        }
        this.f30496r0 = typedArrayH.getBoolean(R$styleable.MaterialToolbar_titleCentered, false);
        this.f30497s0 = typedArrayH.getBoolean(R$styleable.MaterialToolbar_subtitleCentered, false);
        int i12 = typedArrayH.getInt(R$styleable.MaterialToolbar_logoScaleType, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f30494w0;
            if (i12 < scaleTypeArr.length) {
                this.f30498t0 = scaleTypeArr[i12];
            }
        }
        if (typedArrayH.hasValue(R$styleable.MaterialToolbar_logoAdjustViewBounds)) {
            this.f30499u0 = Boolean.valueOf(typedArrayH.getBoolean(R$styleable.MaterialToolbar_logoAdjustViewBounds, false));
        }
        typedArrayH.recycle();
        T(context2);
    }
}
