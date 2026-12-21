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
import p189o5.h;
import p189o5.k;
import p189o5.n;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class MaterialCardView extends CardView implements Checkable, n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f30749n = {R.attr.state_checkable};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f30750o = {R.attr.state_checked};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f30751p = {R$attr.state_dragged};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f30752q = R$style.Widget_MaterialComponents_CardView;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.material.card.a f30753j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f30754k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30755l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30756m;

    public interface a {
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialCardViewStyle);
    }

    private void f() {
        this.f30753j.i();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f30753j.j().getBounds());
        return rectF;
    }

    public boolean g() {
        com.google.android.material.card.a aVar = this.f30753j;
        return aVar != null && aVar.D();
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f30753j.k();
    }

    public ColorStateList getCardForegroundColor() {
        return this.f30753j.l();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f30753j.m();
    }

    public int getCheckedIconGravity() {
        return this.f30753j.n();
    }

    public int getCheckedIconMargin() {
        return this.f30753j.o();
    }

    public int getCheckedIconSize() {
        return this.f30753j.p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f30753j.q();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f30753j.A().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f30753j.A().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f30753j.A().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f30753j.A().top;
    }

    public float getProgress() {
        return this.f30753j.u();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f30753j.s();
    }

    public ColorStateList getRippleColor() {
        return this.f30753j.v();
    }

    public k getShapeAppearanceModel() {
        return this.f30753j.w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f30753j.x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f30753j.y();
    }

    public int getStrokeWidth() {
        return this.f30753j.z();
    }

    public boolean h() {
        return this.f30756m;
    }

    void i(int i10, int i11, int i12, int i13) {
        super.d(i10, i11, i12, i13);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f30755l;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.f(this, this.f30753j.j());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        if (g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f30749n);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f30750o);
        }
        if (h()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f30751p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(g());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f30753j.H(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f30754k) {
            if (!this.f30753j.C()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f30753j.I(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.f30753j.J(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        this.f30753j.d0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f30753j.K(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f30753j.L(z10);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f30755l != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f30753j.N(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        if (this.f30753j.n() != i10) {
            this.f30753j.O(i10);
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.f30753j.P(i10);
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.f30753j.P(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconResource(int i10) {
        this.f30753j.N(p053e.a.b(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.f30753j.Q(i10);
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.f30753j.Q(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f30753j.R(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        com.google.android.material.card.a aVar = this.f30753j;
        if (aVar != null) {
            aVar.b0();
        }
    }

    public void setDragged(boolean z10) {
        if (this.f30756m != z10) {
            this.f30756m = z10;
            refreshDrawableState();
            f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f30753j.f0();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        this.f30753j.f0();
        this.f30753j.c0();
    }

    public void setProgress(float f10) {
        this.f30753j.T(f10);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        this.f30753j.S(f10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f30753j.U(colorStateList);
    }

    public void setRippleColorResource(int i10) {
        this.f30753j.U(p053e.a.a(getContext(), i10));
    }

    @Override // p189o5.n
    public void setShapeAppearanceModel(k kVar) {
        setClipToOutline(kVar.u(getBoundsAsRectF()));
        this.f30753j.V(kVar);
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeWidth(int i10) {
        this.f30753j.X(i10);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        this.f30753j.f0();
        this.f30753j.c0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (g() && isEnabled()) {
            this.f30755l = !this.f30755l;
            refreshDrawableState();
            f();
            this.f30753j.M(this.f30755l);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f30752q;
        super(p215q5.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f30755l = false;
        this.f30756m = false;
        this.f30754k = true;
        TypedArray typedArrayH = m.h(getContext(), attributeSet, R$styleable.MaterialCardView, i10, i11, new int[0]);
        com.google.android.material.card.a aVar = new com.google.android.material.card.a(this, attributeSet, i10, i11);
        this.f30753j = aVar;
        aVar.J(super.getCardBackgroundColor());
        aVar.Y(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        aVar.G(typedArrayH);
        typedArrayH.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f30753j.J(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f30753j.W(colorStateList);
        invalidate();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }
}
