package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import p043p5.h;
import p043p5.k;
import p043p5.n;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class MaterialCardView extends CardView implements Checkable, n {
    private static final int[] n = {R.attr.state_checkable};
    private static final int[] o = {R.attr.state_checked};
    private static final int[] p = {R$attr.state_dragged};
    private static final int q = R$style.Widget_MaterialComponents_CardView;
    private final com.google.android.material.card.a j;
    private boolean k;
    private boolean l;
    private boolean m;

    public interface a {
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialCardViewStyle);
    }

    private void f() {
        this.j.i();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.j.j().getBounds());
        return rectF;
    }

    public boolean g() {
        com.google.android.material.card.a aVar = this.j;
        return aVar != null && aVar.D();
    }

    public ColorStateList getCardBackgroundColor() {
        return this.j.k();
    }

    public ColorStateList getCardForegroundColor() {
        return this.j.l();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.j.m();
    }

    public int getCheckedIconGravity() {
        return this.j.n();
    }

    public int getCheckedIconMargin() {
        return this.j.o();
    }

    public int getCheckedIconSize() {
        return this.j.p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.j.q();
    }

    public int getContentPaddingBottom() {
        return this.j.A().bottom;
    }

    public int getContentPaddingLeft() {
        return this.j.A().left;
    }

    public int getContentPaddingRight() {
        return this.j.A().right;
    }

    public int getContentPaddingTop() {
        return this.j.A().top;
    }

    public float getProgress() {
        return this.j.u();
    }

    public float getRadius() {
        return this.j.s();
    }

    public ColorStateList getRippleColor() {
        return this.j.v();
    }

    public k getShapeAppearanceModel() {
        return this.j.w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.j.x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.j.y();
    }

    public int getStrokeWidth() {
        return this.j.z();
    }

    public boolean h() {
        return this.m;
    }

    void i(int i, int i2, int i3, int i4) {
        super.d(i, i2, i3, i4);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        h.f(this, this.j.j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(i + 3);
        if (g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, n);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o);
        }
        if (h()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, p);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super/*android.view.View*/.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(g());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.j.H(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.k) {
            if (!this.j.C()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.j.I(true);
            }
            super/*android.view.View*/.setBackgroundDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void setBackgroundInternal(Drawable drawable) {
        super/*android.view.View*/.setBackgroundDrawable(drawable);
    }

    public void setCardBackgroundColor(int i) {
        this.j.J(ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.j.d0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.j.K(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.j.L(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.l != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.j.N(drawable);
    }

    public void setCheckedIconGravity(int i) {
        if (this.j.n() != i) {
            this.j.O(i);
        }
    }

    public void setCheckedIconMargin(int i) {
        this.j.P(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.j.P(getResources().getDimensionPixelSize(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconResource(int i) {
        this.j.N(e.a.b(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.j.Q(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.j.Q(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.j.R(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setClickable(boolean z) {
        super/*android.view.View*/.setClickable(z);
        com.google.android.material.card.a aVar = this.j;
        if (aVar != null) {
            aVar.b0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDragged(boolean z) {
        if (this.m != z) {
            this.m = z;
            refreshDrawableState();
            f();
            invalidate();
        }
    }

    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.j.f0();
    }

    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.j.f0();
        this.j.c0();
    }

    public void setProgress(float f) {
        this.j.T(f);
    }

    public void setRadius(float f) {
        super.setRadius(f);
        this.j.S(f);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.j.U(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRippleColorResource(int i) {
        this.j.U(e.a.a(getContext(), i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p043p5.n
    public void setShapeAppearanceModel(k kVar) {
        setClipToOutline(kVar.u(getBoundsAsRectF()));
        this.j.V(kVar);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeWidth(int i) {
        this.j.X(i);
        invalidate();
    }

    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.j.f0();
        this.j.c0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Checkable
    public void toggle() {
        if (g() && isEnabled()) {
            this.l = !this.l;
            refreshDrawableState();
            f();
            this.j.M(this.l);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        int i2 = q;
        super(p049r5.a.c(context, attributeSet, i, i2), attributeSet, i);
        this.l = false;
        this.m = false;
        this.k = true;
        TypedArray typedArrayH = m.h(getContext(), attributeSet, R$styleable.MaterialCardView, i, i2, new int[0]);
        com.google.android.material.card.a aVar = new com.google.android.material.card.a(this, attributeSet, i, i2);
        this.j = aVar;
        aVar.J(super.getCardBackgroundColor());
        aVar.Y(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        aVar.G(typedArrayH);
        typedArrayH.recycle();
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.j.J(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeColor(ColorStateList colorStateList) {
        this.j.W(colorStateList);
        invalidate();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }
}
