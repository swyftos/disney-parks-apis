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
import gb0.j;
import gb0.n;
import gb0.q;
import qa0.c;
import qa0.l;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
public class MaterialCardView extends CardView implements Checkable, q {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.cardview.widget.CardView";
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_END = 8388693;
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_START = 8388691;
    public static final int CHECKED_ICON_GRAVITY_TOP_END = 8388661;
    public static final int CHECKED_ICON_GRAVITY_TOP_START = 8388659;
    private static final String LOG_TAG = "MaterialCardView";
    private final b cardViewHelper;
    private boolean checked;
    private boolean dragged;
    private boolean isParentCardViewDoneInitializing;
    private a onCheckedChangeListener;
    private static final int[] CHECKABLE_STATE_SET = {R.attr.state_checkable};
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int[] DRAGGED_STATE_SET = {c.state_dragged};
    private static final int DEF_STYLE_RES = l.Widget_MaterialComponents_CardView;

    public interface a {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private void forceRippleRedrawIfNeeded() {
        this.cardViewHelper.i();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.cardViewHelper.j().getBounds());
        return rectF;
    }

    public ColorStateList getCardBackgroundColor() {
        return this.cardViewHelper.k();
    }

    public ColorStateList getCardForegroundColor() {
        return this.cardViewHelper.l();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.cardViewHelper.m();
    }

    public int getCheckedIconGravity() {
        return this.cardViewHelper.n();
    }

    public int getCheckedIconMargin() {
        return this.cardViewHelper.o();
    }

    public int getCheckedIconSize() {
        return this.cardViewHelper.p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.cardViewHelper.q();
    }

    public int getContentPaddingBottom() {
        return this.cardViewHelper.A().bottom;
    }

    public int getContentPaddingLeft() {
        return this.cardViewHelper.A().left;
    }

    public int getContentPaddingRight() {
        return this.cardViewHelper.A().right;
    }

    public int getContentPaddingTop() {
        return this.cardViewHelper.A().top;
    }

    public float getProgress() {
        return this.cardViewHelper.u();
    }

    public float getRadius() {
        return this.cardViewHelper.s();
    }

    public ColorStateList getRippleColor() {
        return this.cardViewHelper.v();
    }

    public n getShapeAppearanceModel() {
        return this.cardViewHelper.w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.cardViewHelper.x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.cardViewHelper.y();
    }

    public int getStrokeWidth() {
        return this.cardViewHelper.z();
    }

    public boolean isCheckable() {
        b bVar = this.cardViewHelper;
        return bVar != null && bVar.D();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.checked;
    }

    public boolean isDragged() {
        return this.dragged;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        this.cardViewHelper.d0();
        j.f(this, this.cardViewHelper.j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(i + 3);
        if (isCheckable()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, CHECKABLE_STATE_SET);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, CHECKED_STATE_SET);
        }
        if (isDragged()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, DRAGGED_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super/*android.view.View*/.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
        accessibilityEvent.setChecked(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.cardViewHelper.H(getMeasuredWidth(), getMeasuredHeight());
    }

    void setAncestorContentPadding(int i, int i2, int i3, int i4) {
        super.setContentPadding(i, i2, i3, i4);
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.isParentCardViewDoneInitializing) {
            if (!this.cardViewHelper.C()) {
                LogInstrumentation.i(LOG_TAG, "Setting a custom background is not supported.");
                this.cardViewHelper.I(true);
            }
            super/*android.view.View*/.setBackgroundDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void setBackgroundInternal(Drawable drawable) {
        super/*android.view.View*/.setBackgroundDrawable(drawable);
    }

    public void setCardBackgroundColor(int i) {
        this.cardViewHelper.J(ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.cardViewHelper.f0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.cardViewHelper.K(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.cardViewHelper.L(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.checked != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.cardViewHelper.O(drawable);
    }

    public void setCheckedIconGravity(int i) {
        if (this.cardViewHelper.n() != i) {
            this.cardViewHelper.P(i);
        }
    }

    public void setCheckedIconMargin(int i) {
        this.cardViewHelper.Q(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.cardViewHelper.Q(getResources().getDimensionPixelSize(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconResource(int i) {
        this.cardViewHelper.O(j.a.b(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.cardViewHelper.R(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.cardViewHelper.R(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.cardViewHelper.S(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setClickable(boolean z) {
        super/*android.view.View*/.setClickable(z);
        b bVar = this.cardViewHelper;
        if (bVar != null) {
            bVar.d0();
        }
    }

    public void setContentPadding(int i, int i2, int i3, int i4) {
        this.cardViewHelper.Z(i, i2, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDragged(boolean z) {
        if (this.dragged != z) {
            this.dragged = z;
            refreshDrawableState();
            forceRippleRedrawIfNeeded();
            invalidate();
        }
    }

    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.cardViewHelper.h0();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }

    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.cardViewHelper.h0();
        this.cardViewHelper.e0();
    }

    public void setProgress(float f) {
        this.cardViewHelper.U(f);
    }

    public void setRadius(float f) {
        super.setRadius(f);
        this.cardViewHelper.T(f);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.cardViewHelper.V(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRippleColorResource(int i) {
        this.cardViewHelper.V(j.a.a(getContext(), i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gb0.q
    public void setShapeAppearanceModel(n nVar) {
        setClipToOutline(nVar.v(getBoundsAsRectF()));
        this.cardViewHelper.W(nVar);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeWidth(int i) {
        this.cardViewHelper.Y(i);
        invalidate();
    }

    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.cardViewHelper.h0();
        this.cardViewHelper.e0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Checkable
    public void toggle() {
        if (isCheckable() && isEnabled()) {
            this.checked = !this.checked;
            refreshDrawableState();
            forceRippleRedrawIfNeeded();
            this.cardViewHelper.N(this.checked, true);
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.materialCardViewStyle);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.cardViewHelper.J(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeColor(ColorStateList colorStateList) {
        this.cardViewHelper.X(colorStateList);
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        int i2 = DEF_STYLE_RES;
        super(ib0.a.d(context, attributeSet, i, i2), attributeSet, i);
        this.checked = false;
        this.dragged = false;
        this.isParentCardViewDoneInitializing = true;
        TypedArray typedArrayI = com.google.android.material.internal.l.i(getContext(), attributeSet, m.MaterialCardView, i, i2, new int[0]);
        b bVar = new b(this, attributeSet, i, i2);
        this.cardViewHelper = bVar;
        bVar.J(super.getCardBackgroundColor());
        bVar.Z(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        bVar.G(typedArrayI);
        typedArrayI.recycle();
    }
}
