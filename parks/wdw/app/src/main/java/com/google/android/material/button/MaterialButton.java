package com.google.android.material.button;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.customview.view.AbsSavedState;
import bb0.h;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.o;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import gb0.n;
import gb0.q;
import gb0.s;
import gb0.t;
import java.util.Iterator;
import java.util.LinkedHashSet;
import n5.f;
import n5.i;
import n5.j;
import qa0.l;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
public class MaterialButton extends AppCompatButton implements Checkable, q {
    private static final int[] C = {R.attr.state_checkable};
    private static final int[] D = {R.attr.state_checked};
    private static final int E = l.Widget_MaterialComponents_Button;
    private static final int F = qa0.c.materialSizeOverlay;
    private static final f<MaterialButton> G = new a("widthIncrease");
    private float A;
    private i B;
    private final d a;
    private final LinkedHashSet<b> b;
    private c c;
    private PorterDuff.Mode d;
    private ColorStateList e;
    private Drawable f;
    private String g;
    private int h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private float p;
    private int q;
    private int r;
    private LinearLayout.LayoutParams s;
    private boolean t;
    private int u;
    private boolean v;
    int w;
    t x;
    int y;
    private float z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel) {
            this.c = parcel.readInt() == 1;
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            b(parcel);
        }
    }

    class a extends f<MaterialButton> {
        a(String str) {
            super(str);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(MaterialButton materialButton) {
            return materialButton.getDisplayedWidthIncrease();
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(MaterialButton materialButton, float f) {
            materialButton.setDisplayedWidthIncrease(f);
        }
    }

    public interface b {
        void a(MaterialButton materialButton, boolean z);
    }

    interface c {
        void a(MaterialButton materialButton, boolean z);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qa0.c.materialButtonStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(MaterialButton materialButton) {
        materialButton.u = materialButton.getOpticalCenterShift();
        materialButton.s();
        materialButton.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(MaterialButton materialButton, float f) {
        int i = (int) (f * 0.11f);
        if (materialButton.u != i) {
            materialButton.u = i;
            materialButton.s();
            materialButton.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private j e() {
        return h.h(getContext(), qa0.c.motionSpringFastSpatial, l.Motion_Material3_Spring_Standard_Fast_Spatial);
    }

    private void f() {
        i iVar = new i(this, G);
        this.B = iVar;
        iVar.y(e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        gb0.i iVarG;
        if (this.t && this.v && (iVarG = this.a.g()) != null) {
            return (int) (iVarG.B() * 0.11f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = BitmapDescriptorFactory.HUE_RED;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    private boolean h() {
        int i = this.n;
        return i == 3 || i == 4;
    }

    private boolean i() {
        int i = this.n;
        return i == 1 || i == 2;
    }

    private boolean j() {
        int i = this.n;
        return i == 16 || i == 32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean k() {
        return (getParent() instanceof MaterialButtonGroup) && ((MaterialButtonGroup) getParent()).getOrientation() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean l() {
        return getLayoutDirection() == 1;
    }

    private boolean m() {
        d dVar = this.a;
        return (dVar == null || dVar.q()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void n(boolean z) {
        if (this.x == null) {
            return;
        }
        if (this.B == null) {
            f();
        }
        if (this.v) {
            this.B.t(Math.min(this.y, this.x.e(getDrawableState()).a.a(getWidth())));
            if (z) {
                this.B.z();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void p() {
        if (i()) {
            setCompoundDrawablesRelative(this.f, null, null, null);
        } else if (h()) {
            setCompoundDrawablesRelative(null, null, this.f, null);
        } else if (j()) {
            setCompoundDrawablesRelative(null, this.f, null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void q(boolean z) {
        Drawable drawable = this.f;
        if (drawable != null) {
            Drawable drawableMutate = n4.a.r(drawable).mutate();
            this.f = drawableMutate;
            drawableMutate.setTintList(this.e);
            PorterDuff.Mode mode = this.d;
            if (mode != null) {
                this.f.setTintMode(mode);
            }
            int intrinsicWidth = this.h;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f.getIntrinsicWidth();
            }
            int intrinsicHeight = this.h;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f;
            int i = this.i;
            int i2 = this.j;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.f.setVisible(true, z);
        }
        if (z) {
            p();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((!i() || drawable3 == this.f) && ((!h() || drawable5 == this.f) && (!j() || drawable4 == this.f))) {
            return;
        }
        p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(int i, int i2) {
        if (this.f == null || getLayout() == null) {
            return;
        }
        if (!i() && !h()) {
            if (j()) {
                this.i = 0;
                if (this.n == 16) {
                    this.j = 0;
                    q(false);
                    return;
                }
                int intrinsicHeight = this.h;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.k) - getPaddingBottom()) / 2);
                if (this.j != iMax) {
                    this.j = iMax;
                    q(false);
                    return;
                }
                return;
            }
            return;
        }
        this.j = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i3 = this.n;
        if (i3 == 1 || i3 == 3 || ((i3 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i3 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.i = 0;
            q(false);
            return;
        }
        int intrinsicWidth = this.h;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - this.k) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (l() != (this.n == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.i != textLayoutWidth) {
            this.i = textLayoutWidth;
            q(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void s() {
        int i = (int) (this.z - this.A);
        int i2 = (i / 2) + this.u;
        getLayoutParams().width = (int) (this.p + i);
        setPaddingRelative(this.q + i2, getPaddingTop(), (this.r + i) - i2, getPaddingBottom());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setCheckedInternal(boolean z) {
        if (!g() || this.l == z) {
            return;
        }
        this.l = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            ((MaterialButtonToggleGroup) getParent()).w(this, this.l);
        }
        if (this.m) {
            return;
        }
        this.m = true;
        Iterator<b> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.l);
        }
        this.m = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setDisplayedWidthIncrease(float f) {
        if (this.z != f) {
            this.z = f;
            s();
            invalidate();
            if (getParent() instanceof MaterialButtonGroup) {
                ((MaterialButtonGroup) getParent()).k(this, (int) this.z);
            }
        }
    }

    public boolean g() {
        d dVar = this.a;
        return dVar != null && dVar.r();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    String getA11yClassName() {
        if (TextUtils.isEmpty(this.g)) {
            return (g() ? CompoundButton.class : Button.class).getName();
        }
        return this.g;
    }

    int getAllowedWidthDecrease() {
        return this.w;
    }

    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m()) {
            return this.a.b();
        }
        return 0;
    }

    public j getCornerSpringForce() {
        return this.a.c();
    }

    public Drawable getIcon() {
        return this.f;
    }

    public int getIconGravity() {
        return this.n;
    }

    public int getIconPadding() {
        return this.k;
    }

    public int getIconSize() {
        return this.h;
    }

    public ColorStateList getIconTint() {
        return this.e;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.d;
    }

    public int getInsetBottom() {
        return this.a.d();
    }

    public int getInsetTop() {
        return this.a.e();
    }

    public ColorStateList getRippleColor() {
        if (m()) {
            return this.a.i();
        }
        return null;
    }

    public n getShapeAppearanceModel() {
        if (m()) {
            return this.a.j();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public s getStateListShapeAppearanceModel() {
        if (m()) {
            return this.a.k();
        }
        throw new IllegalStateException("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m()) {
            return this.a.l();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m()) {
            return this.a.m();
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        return m() ? this.a.n() : super.getSupportBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m() ? this.a.o() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void o() {
        LinearLayout.LayoutParams layoutParams = this.s;
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
            this.s = null;
            this.p = -1.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (m()) {
            gb0.j.f(this, this.a.g());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(i + 2);
        if (g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, C);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, D);
        }
        return iArrOnCreateDrawableState;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(g());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        r(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.o != i6) {
            this.o = i6;
            this.p = -1.0f;
        }
        if (this.p == -1.0f) {
            this.p = getMeasuredWidth();
            if (this.s == null && (getParent() instanceof MaterialButtonGroup) && ((MaterialButtonGroup) getParent()).getButtonSizeChange() != null) {
                this.s = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.s);
                layoutParams.width = (int) this.p;
                setLayoutParams(layoutParams);
            }
        }
        if (this.w == -1) {
            if (this.f == null) {
                i5 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.h;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.f.getIntrinsicWidth();
                }
                i5 = iconPadding + intrinsicWidth;
            }
            this.w = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.q == -1) {
            this.q = getPaddingStart();
        }
        if (this.r == -1) {
            this.r = getPaddingEnd();
        }
        this.v = k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super/*android.view.View*/.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super/*android.view.View*/.onRestoreInstanceState(savedState.a());
        setChecked(savedState.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, com.google.android.material.button.MaterialButton$SavedState] */
    public Parcelable onSaveInstanceState() {
        ?? savedState = new SavedState(super/*android.view.View*/.onSaveInstanceState());
        savedState.c = this.l;
        return savedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        r(getMeasuredWidth(), getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean performClick() {
        if (isEnabled() && this.a.s()) {
            toggle();
        }
        return super/*android.view.View*/.performClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void refreshDrawableState() {
        super/*android.view.View*/.refreshDrawableState();
        if (this.f != null) {
            if (this.f.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.g = str;
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundColor(int i) {
        if (m()) {
            this.a.u(i);
        } else {
            super/*android.view.View*/.setBackgroundColor(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            LogInstrumentation.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.a.v();
            super.setBackgroundDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? j.a.b(getContext(), i) : null);
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (m()) {
            this.a.w(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInternal(z);
    }

    public void setCornerRadius(int i) {
        if (m()) {
            this.a.x(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCornerRadiusResource(int i) {
        if (m()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCornerSpringForce(j jVar) {
        this.a.z(jVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void setDisplayedWidthDecrease(int i) {
        this.A = Math.min(i, this.w);
        s();
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f) {
        super/*android.view.View*/.setElevation(f);
        if (m()) {
            this.a.g().h0(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIcon(Drawable drawable) {
        if (this.f != drawable) {
            this.f = drawable;
            q(true);
            r(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconGravity(int i) {
        if (this.n != i) {
            this.n = i;
            r(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconPadding(int i) {
        if (this.k != i) {
            this.k = i;
            setCompoundDrawablePadding(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconResource(int i) {
        setIcon(i != 0 ? j.a.b(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.h != i) {
            this.h = i;
            q(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.e != colorStateList) {
            this.e = colorStateList;
            q(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.d != mode) {
            this.d = mode;
            q(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconTintResource(int i) {
        setIconTint(j.a.a(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.a.A(i);
    }

    public void setInsetTop(int i) {
        this.a.B(i);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(c cVar) {
        this.c = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOpticalCenterEnabled(boolean z) {
        if (this.t != z) {
            this.t = z;
            if (z) {
                this.a.y(new gb0.i.d() { // from class: com.google.android.material.button.a
                    @Override // gb0.i.d
                    public final void a(float f) {
                        MaterialButton.b(this.a, f);
                    }
                });
            } else {
                this.a.y(null);
            }
            post(new Runnable() { // from class: com.google.android.material.button.b
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialButton.a(this.a);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPressed(boolean z) {
        c cVar = this.c;
        if (cVar != null) {
            cVar.a(this, z);
        }
        super/*android.view.View*/.setPressed(z);
        n(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m()) {
            this.a.C(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRippleColorResource(int i) {
        if (m()) {
            setRippleColor(j.a.a(getContext(), i));
        }
    }

    @Override // gb0.q
    public void setShapeAppearanceModel(n nVar) {
        if (!m()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.a.D(nVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z) {
        if (m()) {
            this.a.E(z);
        }
    }

    void setSizeChange(t tVar) {
        if (this.x != tVar) {
            this.x = tVar;
            n(true);
        }
    }

    public void setStateListShapeAppearanceModel(s sVar) {
        if (!m()) {
            throw new IllegalStateException("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        if (this.a.c() == null && sVar.f()) {
            this.a.z(e());
        }
        this.a.F(sVar);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m()) {
            this.a.G(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeColorResource(int i) {
        if (m()) {
            setStrokeColor(j.a.a(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m()) {
            this.a.H(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeWidthResource(int i) {
        if (m()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m()) {
            this.a.I(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m()) {
            this.a.J(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAlignment(int i) {
        super/*android.view.View*/.setTextAlignment(i);
        r(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.a.K(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setWidth(int i) {
        this.p = -1.0f;
        super/*android.widget.TextView*/.setWidth(i);
    }

    void setWidthChangeMax(int i) {
        if (this.y != i) {
            this.y = i;
            n(true);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.l);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        int i2 = E;
        super(ib0.a.e(context, attributeSet, i, i2, new int[]{F}), attributeSet, i);
        this.b = new LinkedHashSet<>();
        this.l = false;
        this.m = false;
        this.o = -1;
        this.p = -1.0f;
        this.q = -1;
        this.r = -1;
        this.w = -1;
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, m.MaterialButton, i, i2, new int[0]);
        this.k = typedArrayI.getDimensionPixelSize(m.MaterialButton_iconPadding, 0);
        this.d = o.j(typedArrayI.getInt(m.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.e = db0.c.a(getContext(), typedArrayI, m.MaterialButton_iconTint);
        this.f = db0.c.d(getContext(), typedArrayI, m.MaterialButton_icon);
        this.n = typedArrayI.getInteger(m.MaterialButton_iconGravity, 1);
        this.h = typedArrayI.getDimensionPixelSize(m.MaterialButton_iconSize, 0);
        s sVarB = s.b(context2, typedArrayI, m.MaterialButton_shapeAppearance);
        n nVarC = sVarB != null ? sVarB.c(true) : n.e(context2, attributeSet, i, i2).m();
        boolean z = typedArrayI.getBoolean(m.MaterialButton_opticalCenterEnabled, false);
        d dVar = new d(this, nVarC);
        this.a = dVar;
        dVar.t(typedArrayI);
        setCheckedInternal(typedArrayI.getBoolean(m.MaterialButton_android_checked, false));
        if (sVarB != null) {
            dVar.z(e());
            dVar.F(sVarB);
        }
        setOpticalCenterEnabled(z);
        typedArrayI.recycle();
        setCompoundDrawablePadding(this.k);
        q(this.f != null);
    }
}
