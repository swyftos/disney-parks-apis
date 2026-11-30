package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.r0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.g;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import i90.k;
import i90.l;
import i90.m;
import j90.h;
import java.util.List;
import v90.d;
import v90.f;
import y4.j;
import y90.n;
import y90.q;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Instrumented
public class Chip extends AppCompatCheckBox implements com.google.android.material.chip.a.InterfaceC0008a, q, Checkable {
    private static final int s = l.y;
    private static final Rect t = new Rect();
    private static final int[] u = {R.attr.state_selected};
    private static final int[] v = {R.attr.state_checkable};
    private com.google.android.material.chip.a a;
    private InsetDrawable b;
    private RippleDrawable c;
    private View.OnClickListener d;
    private CompoundButton.OnCheckedChangeListener e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private CharSequence m;
    private final c n;
    private boolean o;
    private final Rect p;
    private final RectF q;
    private final f r;

    class a extends f {
        a() {
        }

        @Override // v90.f
        public void a(int i) {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.TextView, com.google.android.material.chip.Chip] */
        @Override // v90.f
        public void b(Typeface typeface, boolean z) {
            ?? r1 = Chip.this;
            r1.setText(((Chip) r1).a.f3() ? Chip.this.a.z1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.a != null) {
                Chip.this.a.getOutline(outline);
            } else {
                outline.setAlpha(BitmapDescriptorFactory.HUE_RED);
            }
        }
    }

    private class c extends androidx.customview.widget.a {
        /* JADX WARN: Multi-variable type inference failed */
        c(Chip chip) {
            super(chip);
        }

        protected int getVirtualViewAt(float f, float f2) {
            return (Chip.this.n() && Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }

        protected void getVisibleVirtualViews(List<Integer> list) {
            list.add(0);
            if (Chip.this.n() && Chip.this.s() && Chip.this.d != null) {
                list.add(1);
            }
        }

        protected boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0) {
                return Chip.this.performClick();
            }
            if (i == 1) {
                return Chip.this.t();
            }
            return false;
        }

        protected void onPopulateNodeForHost(j jVar) {
            jVar.o0(Chip.this.r());
            jVar.r0(Chip.this.isClickable());
            jVar.q0(Chip.this.getAccessibilityClassName());
            jVar.a1(Chip.this.getText());
        }

        protected void onPopulateNodeForVirtualView(int i, j jVar) {
            CharSequence charSequence = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            if (i != 1) {
                jVar.u0(ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
                jVar.m0(Chip.t);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                jVar.u0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                int i2 = k.q;
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                jVar.u0(context.getString(i2, charSequence).trim());
            }
            jVar.m0(Chip.this.getCloseIconTouchBoundsInt());
            jVar.b(j.a.i);
            jVar.z0(Chip.this.isEnabled());
            jVar.q0(Button.class.getName());
        }

        protected void onVirtualViewKeyboardFocusChanged(int i, boolean z) {
            if (i == 1) {
                Chip.this.i = z;
            }
            if (Chip.this.a.P1(Chip.this.i)) {
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i90.c.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.a) == null) {
            return;
        }
        int iB1 = (int) (aVar.b1() + this.a.B1() + this.a.I0());
        int iG1 = (int) (this.a.g1() + this.a.C1() + this.a.E0());
        if (this.b != null) {
            Rect rect = new Rect();
            this.b.getPadding(rect);
            iG1 += rect.left;
            iB1 += rect.right;
        }
        setPaddingRelative(iG1, getPaddingTop(), iB1, getPaddingBottom());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void B() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.p(getContext(), paint, this.r);
        }
    }

    private void C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            LogInstrumentation.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            LogInstrumentation.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    public static /* synthetic */ void b(Chip chip, CompoundButton compoundButton, boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.e;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.q.setEmpty();
        if (n() && this.d != null) {
            this.a.q1(this.q);
        }
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.p.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.p;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.A1();
        }
        return null;
    }

    private void k(com.google.android.material.chip.a aVar) {
        aVar.I2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    private int[] l() {
        ?? IsEnabled = isEnabled();
        int i = IsEnabled;
        if (this.i) {
            i = IsEnabled + 1;
        }
        int i2 = i;
        if (this.h) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.g) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (isChecked()) {
            i4 = i3 + 1;
        }
        int[] iArr = new int[i4];
        int i5 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i5 = 1;
        }
        if (this.i) {
            iArr[i5] = 16842908;
            i5++;
        }
        if (this.h) {
            iArr[i5] = 16843623;
            i5++;
        }
        if (this.g) {
            iArr[i5] = 16842919;
            i5++;
        }
        if (isChecked()) {
            iArr[i5] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        com.google.android.material.chip.a aVar = this.a;
        return (aVar == null || aVar.j1() == null) ? false : true;
    }

    private void o(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context, attributeSet, m.L0, i, s, new int[0]);
        this.j = typedArrayI.getBoolean(m.r1, false);
        this.l = (int) Math.ceil(typedArrayI.getDimension(m.f1, v90.b.e(context)));
        typedArrayI.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void p() {
        setOutlineProvider(new b());
    }

    private void q(int i, int i2, int i3, int i4) {
        this.b = new InsetDrawable((Drawable) this.a, i, i2, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setCloseIconHovered(boolean z) {
        if (this.h != z) {
            this.h = z;
            refreshDrawableState();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setCloseIconPressed(boolean z) {
        if (this.g != z) {
            this.g = z;
            refreshDrawableState();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u() {
        if (this.b != null) {
            this.b = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            y();
        }
    }

    private void w(com.google.android.material.chip.a aVar) {
        if (aVar != null) {
            aVar.I2(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        if (n() && s() && this.d != null) {
            r0.n0(this, this.n);
            this.o = true;
        } else {
            r0.n0(this, (androidx.core.view.a) null);
            this.o = false;
        }
    }

    private void y() {
        z();
    }

    private void z() {
        this.c = new RippleDrawable(w90.a.d(this.a.x1()), getBackgroundDrawable(), null);
        this.a.e3(false);
        setBackground(this.c);
        A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.chip.a.InterfaceC0008a
    public void a() {
        m(this.l);
        requestLayout();
        invalidateOutline();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.o) {
            return this.n.dispatchHoverEvent(motionEvent) || super/*android.view.View*/.dispatchHoverEvent(motionEvent);
        }
        return super/*android.view.View*/.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.o) {
            return super/*android.view.View*/.dispatchKeyEvent(keyEvent);
        }
        if (!this.n.dispatchKeyEvent(keyEvent) || this.n.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super/*android.view.View*/.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.a;
        if ((aVar == null || !aVar.H1()) ? false : this.a.E2(l())) {
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.m)) {
            return this.m;
        }
        if (!r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).f()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.b;
        return insetDrawable == null ? this.a : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.X0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.Y0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.Z0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? Math.max(BitmapDescriptorFactory.HUE_RED, aVar.a1()) : BitmapDescriptorFactory.HUE_RED;
    }

    public Drawable getChipDrawable() {
        return this.a;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.b1() : BitmapDescriptorFactory.HUE_RED;
    }

    public Drawable getChipIcon() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.c1();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.d1() : BitmapDescriptorFactory.HUE_RED;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.e1();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.f1() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.g1() : BitmapDescriptorFactory.HUE_RED;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.h1();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.i1() : BitmapDescriptorFactory.HUE_RED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.j1();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.k1();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.l1() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.m1() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.n1() : BitmapDescriptorFactory.HUE_RED;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.p1();
        }
        return null;
    }

    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.t1();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getFocusedRect(Rect rect) {
        if (this.o && (this.n.getKeyboardFocusedVirtualViewId() == 1 || this.n.getAccessibilityFocusedVirtualViewId() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super/*android.view.View*/.getFocusedRect(rect);
        }
    }

    public h getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.u1();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.v1() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.w1() : BitmapDescriptorFactory.HUE_RED;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.x1();
        }
        return null;
    }

    public n getShapeAppearanceModel() {
        return this.a.K();
    }

    public h getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.y1();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.B1() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.C1() : BitmapDescriptorFactory.HUE_RED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m(int i) {
        this.l = i;
        if (!v()) {
            if (this.b != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int iMax = Math.max(0, i - this.a.getIntrinsicHeight());
        int iMax2 = Math.max(0, i - this.a.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.b != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.b != null) {
            Rect rect = new Rect();
            this.b.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                y();
                return true;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        q(i2, i3, i2, i3);
        y();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        y90.j.f(this, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, u);
        }
        if (r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super/*android.view.View*/.onFocusChanged(z, i, rect);
        if (this.o) {
            this.n.onFocusChanged(z, i, rect);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super/*android.view.View*/.onHoverEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            j.j1(accessibilityNodeInfo).t0(j.h.a(chipGroup.b(this), 1, chipGroup.c() ? chipGroup.d(this) : -1, 1, false, isChecked()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super/*android.view.View*/.onResolvePointerIcon(motionEvent, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRtlPropertiesChanged(int i) {
        super/*android.view.View*/.onRtlPropertiesChanged(i);
        if (this.k != i) {
            this.k = i;
            A();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.g) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.g) {
                    t();
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super/*android.view.View*/.onTouchEvent(motionEvent);
    }

    public boolean r() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null && aVar.G1();
    }

    public boolean s() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null && aVar.I1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.m = charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.c) {
            super/*android.view.View*/.setBackground(drawable);
        } else {
            LogInstrumentation.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundColor(int i) {
        LogInstrumentation.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.c) {
            super.setBackgroundDrawable(drawable);
        } else {
            LogInstrumentation.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundResource(int i) {
        LogInstrumentation.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        LogInstrumentation.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        LogInstrumentation.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Q1(z);
        }
    }

    public void setCheckableResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.R1(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null) {
            this.f = z;
        } else if (aVar.G1()) {
            super/*android.widget.CompoundButton*/.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.S1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.T1(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.U1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.V1(i);
        }
    }

    public void setCheckedIconVisible(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.W1(i);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Y1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Z1(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.a2(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.b2(i);
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.a;
        if (aVar2 != aVar) {
            w(aVar2);
            this.a = aVar;
            aVar.T2(false);
            k(this.a);
            m(this.l);
        }
    }

    public void setChipEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.c2(f);
        }
    }

    public void setChipEndPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.d2(i);
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.e2(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.f2(i);
        }
    }

    public void setChipIconSize(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.g2(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.h2(i);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.i2(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.j2(i);
        }
    }

    public void setChipIconVisible(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.k2(i);
        }
    }

    public void setChipMinHeight(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.m2(f);
        }
    }

    public void setChipMinHeightResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.n2(i);
        }
    }

    public void setChipStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.o2(f);
        }
    }

    public void setChipStartPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.p2(i);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.q2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.r2(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.s2(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.t2(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.v2(drawable);
        }
        x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.w2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.x2(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.y2(i);
        }
    }

    public void setCloseIconResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.z2(i);
        }
        x();
    }

    public void setCloseIconSize(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.A2(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.B2(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.C2(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.D2(i);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.F2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.G2(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super/*android.widget.TextView*/.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super/*android.widget.TextView*/.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f) {
        super/*android.view.View*/.setElevation(f);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.h0(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.a == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super/*android.widget.TextView*/.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.J2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.j = z;
        m(this.l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGravity(int i) {
        if (i != 8388627) {
            LogInstrumentation.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super/*android.widget.TextView*/.setGravity(i);
        }
    }

    public void setHideMotionSpec(h hVar) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.K2(hVar);
        }
    }

    public void setHideMotionSpecResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.L2(i);
        }
    }

    public void setIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.M2(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.N2(i);
        }
    }

    public void setIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.O2(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.P2(i);
        }
    }

    public void setInternalOnCheckedChangeListener(g<Chip> gVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLayoutDirection(int i) {
        if (this.a == null) {
            return;
        }
        super/*android.view.View*/.setLayoutDirection(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super/*android.widget.TextView*/.setLines(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super/*android.widget.TextView*/.setMaxLines(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMaxWidth(int i) {
        super/*android.widget.TextView*/.setMaxWidth(i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Q2(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super/*android.widget.TextView*/.setMinLines(i);
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.e = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
        x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.R2(colorStateList);
        }
        if (this.a.E1()) {
            return;
        }
        z();
    }

    public void setRippleColorResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.S2(i);
            if (this.a.E1()) {
                return;
            }
            z();
        }
    }

    @Override // y90.q
    public void setShapeAppearanceModel(n nVar) {
        this.a.setShapeAppearanceModel(nVar);
    }

    public void setShowMotionSpec(h hVar) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.U2(hVar);
        }
    }

    public void setShowMotionSpecResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.V2(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super/*android.widget.TextView*/.setSingleLine(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        super/*android.widget.TextView*/.setText(aVar.f3() ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.W2(charSequence);
        }
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.X2(dVar);
        }
        B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Z2(f);
        }
    }

    public void setTextEndPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.a3(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextSize(int i, float f) {
        super/*android.widget.TextView*/.setTextSize(i, f);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.b3(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
        }
        B();
    }

    public void setTextStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.c3(f);
        }
    }

    public void setTextStartPaddingResource(int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.d3(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean t() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.d;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        if (this.o) {
            this.n.sendEventForVirtualView(1, 1);
        }
        return z;
    }

    public boolean v() {
        return this.j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        int i2 = s;
        super(aa0.a.d(context, attributeSet, i, i2), attributeSet, i);
        this.p = new Rect();
        this.q = new RectF();
        this.r = new a();
        Context context2 = getContext();
        C(attributeSet);
        com.google.android.material.chip.a aVarN0 = com.google.android.material.chip.a.N0(context2, attributeSet, i, i2);
        o(context2, attributeSet, i);
        setChipDrawable(aVarN0);
        aVarN0.h0(getElevation());
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, m.L0, i, i2, new int[0]);
        boolean zHasValue = typedArrayI.hasValue(m.w1);
        typedArrayI.recycle();
        this.n = new c(this);
        x();
        if (!zHasValue) {
            p();
        }
        setChecked(this.f);
        setText(aVarN0.z1());
        setEllipsize(aVarN0.t1());
        B();
        if (!this.a.f3()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        A();
        if (v()) {
            setMinHeight(this.l);
        }
        this.k = getLayoutDirection();
        super/*android.widget.CompoundButton*/.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: n90.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Chip.b(this.a, compoundButton, z);
            }
        });
    }

    public void setCloseIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.H2(z);
        }
        x();
    }

    public void setCheckedIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.X1(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.l2(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super/*android.widget.TextView*/.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super/*android.widget.TextView*/.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(Context context, int i) {
        super/*android.widget.TextView*/.setTextAppearance(context, i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Y2(i);
        }
        B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i) {
        super/*android.widget.TextView*/.setTextAppearance(i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.Y2(i);
        }
        B();
    }
}
