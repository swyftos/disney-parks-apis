package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import pa0.j;
import pa0.n;
import pa0.q;
import z90.c;
import z90.l;
import z90.m;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Instrumented
public class MaterialCardView extends CardView implements Checkable, q {
    private static final int[] e = {R.attr.state_checkable};
    private static final int[] f = {R.attr.state_checked};
    private static final int[] g = {c.f0};
    private static final int h = l.v;
    private final b a;
    private boolean b;
    private boolean c;
    private boolean d;

    public interface a {
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.C);
    }

    private void f() {
        this.a.i();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.a.j().getBounds());
        return rectF;
    }

    public boolean g() {
        b bVar = this.a;
        return bVar != null && bVar.D();
    }

    public ColorStateList getCardBackgroundColor() {
        return this.a.k();
    }

    public ColorStateList getCardForegroundColor() {
        return this.a.l();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.a.m();
    }

    public int getCheckedIconGravity() {
        return this.a.n();
    }

    public int getCheckedIconMargin() {
        return this.a.o();
    }

    public int getCheckedIconSize() {
        return this.a.p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.a.q();
    }

    public int getContentPaddingBottom() {
        return this.a.A().bottom;
    }

    public int getContentPaddingLeft() {
        return this.a.A().left;
    }

    public int getContentPaddingRight() {
        return this.a.A().right;
    }

    public int getContentPaddingTop() {
        return this.a.A().top;
    }

    public float getProgress() {
        return this.a.u();
    }

    public float getRadius() {
        return this.a.s();
    }

    public ColorStateList getRippleColor() {
        return this.a.v();
    }

    public n getShapeAppearanceModel() {
        return this.a.w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.a.x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.a.y();
    }

    public int getStrokeWidth() {
        return this.a.z();
    }

    public boolean h() {
        return this.d;
    }

    void i(int i, int i2, int i3, int i4) {
        super.d(i, i2, i3, i4);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        this.a.d0();
        j.f(this, this.a.j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(i + 3);
        if (g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, e);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f);
        }
        if (h()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, g);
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
        this.a.H(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.b) {
            if (!this.a.C()) {
                LogInstrumentation.i("MaterialCardView", "Setting a custom background is not supported.");
                this.a.I(true);
            }
            super/*android.view.View*/.setBackgroundDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void setBackgroundInternal(Drawable drawable) {
        super/*android.view.View*/.setBackgroundDrawable(drawable);
    }

    public void setCardBackgroundColor(int i) {
        this.a.J(ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f2) {
        super.setCardElevation(f2);
        this.a.f0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.a.K(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.a.L(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.c != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.a.O(drawable);
    }

    public void setCheckedIconGravity(int i) {
        if (this.a.n() != i) {
            this.a.P(i);
        }
    }

    public void setCheckedIconMargin(int i) {
        this.a.Q(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.a.Q(getResources().getDimensionPixelSize(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconResource(int i) {
        this.a.O(j.a.b(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.a.R(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.a.R(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.a.S(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setClickable(boolean z) {
        super/*android.view.View*/.setClickable(z);
        b bVar = this.a;
        if (bVar != null) {
            bVar.d0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDragged(boolean z) {
        if (this.d != z) {
            this.d = z;
            refreshDrawableState();
            f();
            invalidate();
        }
    }

    public void setMaxCardElevation(float f2) {
        super.setMaxCardElevation(f2);
        this.a.h0();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }

    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.a.h0();
        this.a.e0();
    }

    public void setProgress(float f2) {
        this.a.U(f2);
    }

    public void setRadius(float f2) {
        super.setRadius(f2);
        this.a.T(f2);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.a.V(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRippleColorResource(int i) {
        this.a.V(j.a.a(getContext(), i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShapeAppearanceModel(n nVar) {
        setClipToOutline(nVar.v(getBoundsAsRectF()));
        this.a.W(nVar);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeWidth(int i) {
        this.a.Y(i);
        invalidate();
    }

    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.a.h0();
        this.a.e0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Checkable
    public void toggle() {
        if (g() && isEnabled()) {
            this.c = !this.c;
            refreshDrawableState();
            f();
            this.a.N(this.c, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        int i2 = h;
        super(ra0.a.d(context, attributeSet, i, i2), attributeSet, i);
        this.c = false;
        this.d = false;
        this.b = true;
        TypedArray typedArrayI = com.google.android.material.internal.l.i(getContext(), attributeSet, m.K4, i, i2, new int[0]);
        b bVar = new b(this, attributeSet, i, i2);
        this.a = bVar;
        bVar.J(super.getCardBackgroundColor());
        bVar.Z(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        bVar.G(typedArrayI);
        typedArrayI.recycle();
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.a.J(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeColor(ColorStateList colorStateList) {
        this.a.X(colorStateList);
        invalidate();
    }
}
